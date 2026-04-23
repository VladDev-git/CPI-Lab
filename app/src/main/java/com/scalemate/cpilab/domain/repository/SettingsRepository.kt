package com.scalemate.cpilab.domain.repository

import com.scalemate.cpilab.domain.model.AppSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeSettings(): Flow<AppSettings>
    suspend fun setCurrency(currency: String)
}