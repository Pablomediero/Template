package com.davidtomas.template

import com.davidtomas.feature.auth.di.authModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

fun initializeKoin(
    config: (KoinApplication.() -> Unit)? = null,
) {
    startKoin {
        config?.invoke(this)
        modules(authModule)
    }
}