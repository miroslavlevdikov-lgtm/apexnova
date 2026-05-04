package gbcorp.c133.apexnova.pro.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c133.apexnova.pro.data.model.ServiceModel
import gbcorp.c133.apexnova.pro.data.repository.APNVServiceRepository
import gbcorp.c133.apexnova.pro.ui.state.APNVDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class APNVServiceViewModel(
    private val serviceRepository: APNVServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<APNVDataUiState<List<ServiceModel>>>(APNVDataUiState.Initial)
    val servicesState: StateFlow<APNVDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    APNVDataUiState.from(services)
                }
            }
        }
    }
}