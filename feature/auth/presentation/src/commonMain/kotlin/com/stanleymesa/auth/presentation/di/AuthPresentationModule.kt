package com.stanleymesa.auth.presentation.di

import com.stanleymesa.auth.presentation.email_verification.EmailVerificationViewModel
import com.stanleymesa.auth.presentation.login.LoginViewModel
import com.stanleymesa.auth.presentation.register.RegisterViewModel
import com.stanleymesa.auth.presentation.register_success.RegisterSuccessViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    viewModelOf(::RegisterViewModel)
    viewModelOf(::RegisterSuccessViewModel)
    viewModelOf(::EmailVerificationViewModel)
    viewModelOf(::LoginViewModel)
}