package com.stanleymesa.chirp.di

import com.stanleymesa.auth.presentation.di.authPresentationModule
import com.stanleymesa.chat.presentation.di.chatPresentationModule
import com.stanleymesa.core.data.di.coreDataModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            coreDataModule,
            authPresentationModule,
            chatPresentationModule
        )
    }
}