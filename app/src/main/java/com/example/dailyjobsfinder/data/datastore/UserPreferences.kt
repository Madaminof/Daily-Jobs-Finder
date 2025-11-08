package com.example.dailyjobsfinder.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore by preferencesDataStore("user_prefs")

@Singleton
class UserPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private fun getRoleKey(uid: String) = stringPreferencesKey("ROLE_$uid")

    suspend fun saveRole(uid: String, role: String) {
        val dsd = withContext(Dispatchers.IO){
            context.dataStore.edit { prefs ->
                prefs[getRoleKey(uid)] = role
            }
        }
        dsd

    }

    suspend fun clearRole(uid: String) {
        context.dataStore.edit { prefs ->
            prefs.remove(getRoleKey(uid))
        }
    }

    suspend fun getRole(uid: String): String? {
        return context.dataStore.data.map { prefs ->
            prefs[getRoleKey(uid)]
        }.firstOrNull()
    }
}
