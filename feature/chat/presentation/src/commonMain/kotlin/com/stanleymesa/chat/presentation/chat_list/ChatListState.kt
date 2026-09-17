package com.stanleymesa.chat.presentation.chat_list

data class ChatListState(
    val paramOne: String = "default",
    val paramTwo: List<String> = emptyList(),
)