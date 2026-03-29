package com.tienthong.app.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MockProgressRepository(
    private val dataStore: DataStore<Preferences>,
) : ProgressRepository {

    private val keyLessons = stringSetPreferencesKey("completed_lessons")
    private val keyStories = stringSetPreferencesKey("read_stories")

    override val completedLessonIds: Flow<Set<String>> = dataStore.data.map { prefs ->
        prefs[keyLessons] ?: emptySet()
    }

    override val readStoryIds: Flow<Set<String>> = dataStore.data.map { prefs ->
        prefs[keyStories] ?: emptySet()
    }

    override suspend fun markLessonCompleted(lessonId: String) {
        dataStore.edit { prefs ->
            val cur = prefs[keyLessons] ?: emptySet()
            prefs[keyLessons] = cur + lessonId
        }
    }

    override suspend fun markStoryRead(storyId: String) {
        dataStore.edit { prefs ->
            val cur = prefs[keyStories] ?: emptySet()
            prefs[keyStories] = cur + storyId
        }
    }
}
