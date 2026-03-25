package com.fuad.walletnotescompose2.utils

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveUser(userId: String, name: String) {
        prefs.edit()
            .putString("user_id", userId)
            .putString("name", name)
            .apply()
    }

    fun getUserId(): String? {
        return prefs.getString("user_id", null)
    }

    fun isLoggedIn(): Boolean {
        return getUserId() != null
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
