package gbcorp.c133.apexnova.pro.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c133.apexnova.pro.data.entity.APNVBookingEntity
import gbcorp.c133.apexnova.pro.data.repository.APNVBookingRepository
import gbcorp.c133.apexnova.pro.ui.state.APNVDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

class APNVCheckoutViewModel(
    private val bookingRepository: APNVBookingRepository,
) : ViewModel() {
    private val _bookingState = MutableStateFlow<APNVDataUiState<APNVBookingEntity>>(APNVDataUiState.Empty)
    val orderState: StateFlow<APNVDataUiState<APNVBookingEntity>>
        get() = _bookingState.asStateFlow()

    private val _emailInvalidState = MutableStateFlow(false)
    val emailInvalidState: StateFlow<Boolean>
        get() = _emailInvalidState.asStateFlow()

    var customerFirstName by mutableStateOf("")
        private set

    var customerLastName by mutableStateOf("")
        private set

    var customerEmail by mutableStateOf("")
        private set

    fun updateCustomerFirstName(input: String) {
        customerFirstName = input
    }

    fun updateCustomerLastName(input: String) {
        customerLastName = input
    }

    fun updateCustomerEmail(input: String) {
        customerEmail = input
        if (_emailInvalidState.value) {
            _emailInvalidState.value = false
        }
    }

    fun placeBooking(serviceId: Int) {
        viewModelScope.launch {
            if (isEmailValid()) {
                _emailInvalidState.update { false }
                val booking = APNVBookingEntity(
                    serviceId = serviceId,
                    bookingNumber = generateBookingsNumber(),
                    customerFirstName = customerFirstName,
                    customerLastName = customerLastName,
                    customerEmail = customerEmail,
                    timestamp = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES),
                )

                bookingRepository.save(booking)
                _bookingState.update { APNVDataUiState.Populated(data = booking) }
            } else {
                _emailInvalidState.update { true }
            }
        }
    }

    private fun isEmailValid(): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(customerEmail).matches()
    }

    private fun generateBookingsNumber(): String {
        val chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
        return (1..8)
            .map { chars.random() }
            .joinToString("")
    }
}