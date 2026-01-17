package com.example.tugasakhir.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.tugasakhir.modeldata.DataAdmin

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE)

    fun saveLoginSession(admin: DataAdmin) {
        prefs.edit().apply {
            putBoolean(Constants.KEY_IS_LOGGED_IN, true)
            putInt(Constants.KEY_USER_ID, admin.id_admin)
            putString(Constants.KEY_USERNAME, admin.username)
            putString(Constants.KEY_EMAIL, admin.email)
            apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false)
    }

    fun getUserId(): Int {
        return prefs.getInt(Constants.KEY_USER_ID, -1)
    }

    fun getUsername(): String? {
        return prefs.getString(Constants.KEY_USERNAME, null)
    }

    fun getEmail(): String? {
        return prefs.getString(Constants.KEY_EMAIL, null)
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}