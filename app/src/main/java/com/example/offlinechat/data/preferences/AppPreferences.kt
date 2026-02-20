package com.example.offlinechat.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class AppPreferences(private val context: Context) {
    private object Keys {
        val DiscoveryCode = stringPreferencesKey("discovery_code")
        val AppLockPin = stringPreferencesKey("app_lock_pin")
        val Theme = stringPreferencesKey("theme")
        val MaxAudioLength = intPreferencesKey("max_audio_length")
        val AutoReconnect = booleanPreferencesKey("auto_reconnect")
        val MeshRelayEnabled = booleanPreferencesKey("mesh_relay_enabled")
    }

    val settings: Flow<PreferencesSnapshot> = context.dataStore.data.map { prefs ->
        PreferencesSnapshot(
            discoveryCode = prefs[Keys.DiscoveryCode] ?: "000000",
            appLockPin = prefs[Keys.AppLockPin],
            theme = prefs[Keys.Theme] ?: "DARK",
            maxAudioLength = prefs[Keys.MaxAudioLength] ?: 30,
            autoReconnect = prefs[Keys.AutoReconnect] ?: true,
            meshRelayEnabled = prefs[Keys.MeshRelayEnabled] ?: false
        )
    }

    suspend fun updateDiscoveryCode(code: String) {
        context.dataStore.edit { it[Keys.DiscoveryCode] = code }
    }
}

data class PreferencesSnapshot(
    val discoveryCode: String,
    val appLockPin: String?,
    val theme: String,
    val maxAudioLength: Int,
    val autoReconnect: Boolean,
    val meshRelayEnabled: Boolean
)
