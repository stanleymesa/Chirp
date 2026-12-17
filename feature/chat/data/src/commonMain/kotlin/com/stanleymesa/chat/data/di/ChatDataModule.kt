package com.stanleymesa.chat.data.di

import com.stanleymesa.chat.data.chat.KtorChatParticipantService
import com.stanleymesa.chat.data.chat.KtorChatService
import com.stanleymesa.chat.domain.chat.ChatParticipantService
import com.stanleymesa.chat.domain.chat.ChatService
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val chatDataModule = module {
    singleOf(::KtorChatParticipantService) bind ChatParticipantService::class
    singleOf(::KtorChatService) bind ChatService::class
}