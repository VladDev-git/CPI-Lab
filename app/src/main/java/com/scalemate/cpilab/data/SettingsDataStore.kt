package com.scalemate.cpilab.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.scalemate.cpilab.data.SettingsDataStore.Keys.CURRENCY
import com.scalemate.cpilab.domain.model.AppSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "app_settings")

class SettingsDataStore(
    private val context: Context
) {

    private object Keys {
        val CURRENCY = stringPreferencesKey("currency")
    }

    val settingsFlow: Flow<AppSettings> =
        context.dataStore.data.map { prefs ->
            AppSettings(
                currency = prefs[CURRENCY] ?: "USD"
            )
        }

    suspend fun setCurrency(value: String) {
        context.dataStore.edit {
            it[CURRENCY] = value
        }
    }
}