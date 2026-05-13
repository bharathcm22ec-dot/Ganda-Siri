package com.gandhasiri.app.ui.screens.auth

import androidx.lifecycle.ViewModel
import com.gandhasiri.app.data.repository.SessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val sessionRepository: SessionRepository
) : ViewModel() {

    fun login(onSuccess: () -> Unit) {
        // In a real app, verify phone/OTP here.
        // For now, we just set the persistent flag.
        sessionRepository.setLoggedIn(true)
        onSuccess()
    }

    fun isLoggedIn(): Boolean = sessionRepository.isLoggedIn()
}
