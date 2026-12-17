package com.stanleymesa.chat.presentation.di

import com.stanleymesa.chat.presentation.chat_detail.ChatDetailViewModel
import com.stanleymesa.chat.presentation.chat_list.ChatListViewModel
import com.stanleymesa.chat.presentation.chat_list_detail.ChatListDetailViewModel
import com.stanleymesa.chat.presentation.create_chat.CreateChatViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val chatPresentationModule = module {
    viewModelOf(::ChatListViewModel)
    viewModelOf(::ChatListDetailViewModel)
    viewModelOf(::CreateChatViewModel)
    viewModelOf(::ChatDetailViewModel)
}