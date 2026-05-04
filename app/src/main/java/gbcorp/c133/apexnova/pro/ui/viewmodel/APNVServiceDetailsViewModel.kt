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

class APNVServiceDetailsViewModel(
    private val serviceRepository: APNVServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<APNVDataUiState<ServiceModel>>(APNVDataUiState.Initial)
    val serviceState: StateFlow<APNVDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    APNVDataUiState.from(service)
                }
            }
        }
    }
}