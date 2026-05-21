package com.davidtomas.template

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.davidtomas.common.navigation.Screen
import com.davidtomas.navigation.SetupNavGraph
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        AnimatedVisibility(
            modifier = Modifier.fillMaxSize(),
            visible = true
        ) {
            SetupNavGraph(
                startDestination = Screen.Auth
            )
        }
    }
}