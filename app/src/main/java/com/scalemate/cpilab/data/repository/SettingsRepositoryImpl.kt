package com.scalemate.cpilab.data.repository

import com.scalemate.cpilab.data.SettingsDataStore
import com.scalemate.cpilab.domain.model.AppSettings
import com.scalemate.cpilab.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val dataStore: SettingsDataStore
) : SettingsRepository {

    override fun observeSettings(): Flow<AppSettings> = dataStore.settingsFlow

    override suspend fun setCurrency(currency: String) = dataStore.setCurrency(currency)
}