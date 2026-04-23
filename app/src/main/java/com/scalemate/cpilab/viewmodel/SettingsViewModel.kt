package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.AppSettings
import com.scalemate.cpilab.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    val settings: StateFlow<AppSettings> =
        repository.observeSettings()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                AppSettings()
            )

    fun setCurrency(currency: String) {
        viewModelScope.launch {
            repository.setCurrency(currency)
        }
    }
}