package com.scalemate.cpilab.data

import com.scalemate.cpilab.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsHolder(
    private val repo: SettingsRepository
) {

    val currencyFlow: Flow<String> =
        repo.observeSettings()
            .map { it.currency }
}