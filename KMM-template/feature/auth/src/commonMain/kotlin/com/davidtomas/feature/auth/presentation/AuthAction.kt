package com.davidtomas.feature.auth.presentation

sealed class AuthAction {
    data object Action: AuthAction()
    data class Action2(val property: String): AuthAction()
}