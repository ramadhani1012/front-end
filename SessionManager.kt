package com.videostreaming.app.utils

import android.content.Context
import android.content.SharedPreferences
import com.videostreaming.app.data.models.User

class SessionManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(
        Constants.PREF_NAME,
        Context.MODE_PRIVATE
    )

    fun saveUserSession(user: User, token: String? = null) {
        prefs.edit().apply {
            putInt(Constants.KEY_USER_ID, user.userId)
            putString(Constants.KEY_USERNAME, user.username)
            putString(Constants.KEY_EMAIL, user.email)
            putString(Constants.KEY_FULL_NAME, user.fullName)
            putString(Constants.KEY_ROLE, user.role)
            token?.let { putString(Constants.KEY_AUTH_TOKEN, it) }
            putBoolean(Constants.KEY_IS_LOGGED_IN, true)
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

    fun getFullName(): String? {
        return prefs.getString(Constants.KEY_FULL_NAME, null)
    }

    fun getRole(): String? {
        return prefs.getString(Constants.KEY_ROLE, null)
    }

    fun getAuthToken(): String? {
        return prefs.getString(Constants.KEY_AUTH_TOKEN, null)
    }

    fun isAdmin(): Boolean {
        return getRole()?.equals(Constants.ROLE_ADMIN, ignoreCase = true) == true
    }

    fun getCurrentUser(): User? {
        return if (isLoggedIn()) {
            User(
                userId = getUserId(),
                username = getUsername() ?: "",
                email = getEmail() ?: "",
                fullName = getFullName() ?: "",
                role = getRole() ?: ""
            )
        } else {
            null
        }
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }

    fun logout() {
        clearSession()
    }
}
