package com.stanleymesa.chirp

import androidx.compose.runtime.*
import com.stanleymesa.auth.presentation.register.RegisterRoot
import com.stanleymesa.core.designsystem.theme.ChirpTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    ChirpTheme {
        RegisterRoot()
    }
}