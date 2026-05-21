package com.davidtomas.template

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController(
    configure = { initializeKoin() }
) { App() }