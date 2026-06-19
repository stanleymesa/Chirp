package com.stanleymesa.auth.presentation.login

sealed interface LoginEvent {
    data object Success : LoginEvent
}