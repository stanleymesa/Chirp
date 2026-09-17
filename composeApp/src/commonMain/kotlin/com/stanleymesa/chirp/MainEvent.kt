package com.stanleymesa.chirp

sealed interface MainEvent {
    data object OnSessionExpired: MainEvent
}