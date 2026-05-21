 package com.davidtomas.feature.auth.presentation

import androidx.compose.runtime.Composable
 import androidx.compose.runtime.LaunchedEffect
 import androidx.lifecycle.Lifecycle
 import androidx.lifecycle.compose.LocalLifecycleOwner
 import androidx.lifecycle.repeatOnLifecycle
 import org.koin.compose.viewmodel.koinViewModel

 @Composable
 fun AuthRoot(
     navigateToList: () -> Unit,
     viewModel: AuthViewModel = koinViewModel(),
 ) {
     val lifecycleOwner = LocalLifecycleOwner.current

     LaunchedEffect(key1 = lifecycleOwner.lifecycle) {
         lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
         }
     }

 //    ObserveAsEvents(viewModel.uiEvent) { event ->
 //        when (event) {
 //            else -> Unit
 //        }
 //    }

     AuthScreen(
         state = viewModel.state,
         onAction = { action ->
             when (action) {

                 else -> viewModel.onAction(action)
             }
         }
     )
 }