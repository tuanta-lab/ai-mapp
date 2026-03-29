package com.tienthong.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "tienthong_prefs")

class OnboardingPreferences(context: Context) {
    val dataStore = context.dataStore

    companion object {
        val KEY_ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
    }

    val onboardingComplete: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[KEY_ONBOARDING_DONE] == true
    }

    suspend fun setOnboardingComplete(done: Boolean) {
        dataStore.edit { it[KEY_ONBOARDING_DONE] = done }
    }
}
