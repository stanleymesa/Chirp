package com.stanleymesa.chirp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.stanleymesa.chirp.navigation.DeepLinkListener
import com.stanleymesa.chirp.navigation.NavigationRoot
import com.stanleymesa.core.designsystem.theme.ChirpTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val navController = rememberNavController()

    DeepLinkListener(navController)

    ChirpTheme {
        NavigationRoot(navController)
    }
}