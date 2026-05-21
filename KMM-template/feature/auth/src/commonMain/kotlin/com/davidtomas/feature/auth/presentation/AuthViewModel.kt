package com.davidtomas.feature.auth.presentation
   
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
   
class AuthViewModel : ViewModel() {
   
   var state by mutableStateOf(AuthState())
       private set

   fun onAction(action: AuthAction) {
       when (action) {
           else -> {}
       }
   }
}