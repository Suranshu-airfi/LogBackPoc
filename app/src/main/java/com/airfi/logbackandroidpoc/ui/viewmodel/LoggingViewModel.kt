package com.airfi.logbackandroidpoc.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.airfi.logbackandroidpoc.data.ConfigRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class LoggingUiState(
    val loggingEnabled: Boolean = ConfigRepository.loggingEnabled,
    val fileLoggingEnabled: Boolean = ConfigRepository.fileLoggingEnabled,
    val autoUploadEnabled: Boolean = ConfigRepository.autoUploadEnabled
)

class LoggingViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoggingUiState())
    val uiState: StateFlow<LoggingUiState> = _uiState

    fun toggleLogging(enabled: Boolean) {
        ConfigRepository.loggingEnabled = enabled
        _uiState.value = _uiState.value.copy(loggingEnabled = enabled)
    }

    fun toggleFileLogging(enabled: Boolean) {
        ConfigRepository.fileLoggingEnabled = enabled
        _uiState.value = _uiState.value.copy(fileLoggingEnabled = enabled)
    }

    fun toggleAutoUpload(enabled: Boolean) {
        ConfigRepository.autoUploadEnabled = enabled
        _uiState.value = _uiState.value.copy(autoUploadEnabled = enabled)
    }
}
