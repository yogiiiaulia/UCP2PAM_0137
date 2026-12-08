
package com.example.ternakku.data.local

import android.content.Context

class TokenManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "ternakku_session",
        Context.MODE_PRIVATE
    )

    fun saveSession(token: String, username: String) {
        preferences.edit()
            .putString("token", token)
            .putString("username", username)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString("token", null)
    }

    fun getUsername(): String? {
        return preferences.getString("username", null)
    }

    fun clearSession() {
        preferences.edit().clear().apply()
    }
}
