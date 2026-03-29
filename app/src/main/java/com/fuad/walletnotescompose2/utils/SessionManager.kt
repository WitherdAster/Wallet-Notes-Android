package com.fuad.walletnotescompose2.utils

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveUser(userId: String, name: String, phone: String = "", token: String? = null) {
        prefs.edit().apply {
            putString("user_id", userId)
            putString("name", name)
            putString("phone", phone)
            if (token != null) {
                putString("token", token)
            }
            apply()
        }
    }

    fun getUserId(): String? {
        return prefs.getString("user_id", null)
    }

    fun getName(): String? {
        return prefs.getString("name", null)
    }

    fun getToken(): String? {
        return prefs.getString("token", null)
    }

    fun getPhone(): String? {
        return prefs.getString("phone", "")
    }

    fun isLoggedIn(): Boolean {
        return getUserId() != null
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
