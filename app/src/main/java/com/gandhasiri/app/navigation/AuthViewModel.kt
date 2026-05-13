package com.gandhasiri.app.navigation

import androidx.lifecycle.ViewModel
import com.gandhasiri.app.data.repository.SessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val sessionRepository: SessionRepository
) : ViewModel() {
    val isLoggedIn: Boolean = sessionRepository.isLoggedIn()
}
