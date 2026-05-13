package com.gandhasiri.app.data.repository

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages the user session and login state.
 */
@Singleton
class SessionRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs = context.getSharedPreferences("gandha_siri_prefs", Context.MODE_PRIVATE)

    /**
     * Checks if the user is currently logged in.
     */
    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)

    /**
     * Sets the login state.
     */
    fun setLoggedIn(loggedIn: Boolean) {
        prefs.edit().putBoolean("is_logged_in", loggedIn).apply()
    }

    /**
     * Clears the session (for logout).
     */
    fun logout() {
        setLoggedIn(false)
    }
}
