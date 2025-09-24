package com.exemplo.app.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private const val DS_NAME = "user_prefs"
private val Context.dataStore by preferencesDataStore(name = DS_NAME)


class PreferencesRepository(private val context: Context) {
    object Keys {
        val NAME = stringPreferencesKey("name")
        val DARK = booleanPreferencesKey("dark_theme")
        val NOTIF = booleanPreferencesKey("notifications")
    }


    val name: Flow<String> = context.dataStore.data.map { it[Keys.NAME] ?: "" }
    val darkTheme: Flow<Boolean> = context.dataStore.data.map { it[Keys.DARK] ?: false }
    val notifications: Flow<Boolean> = context.dataStore.data.map { it[Keys.NOTIF] ?: true }


    suspend fun setName(value: String) {
        context.dataStore.edit { it[Keys.NAME] = value }
    }
    suspend fun setDarkTheme(value: Boolean) {
        context.dataStore.edit { it[Keys.DARK] = value }
    }
    suspend fun setNotifications(value: Boolean) {
        context.dataStore.edit { it[Keys.NOTIF] = value }
    }
}