package com.stanleymesa.auth.presentation.email_verification

sealed interface EmailVerificationAction {
    data object OnCloseClick : EmailVerificationAction
}