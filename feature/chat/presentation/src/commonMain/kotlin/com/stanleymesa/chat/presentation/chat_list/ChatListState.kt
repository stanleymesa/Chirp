package com.stanleymesa.chat.presentation.chat_list

import com.stanleymesa.chat.presentation.model.ChatUi
import com.stanleymesa.core.designsystem.components.avatar.ChatParticipantUi
import com.stanleymesa.core.presentation.util.UiText

data class ChatListState(
    val chats: List<ChatUi> = emptyList(),
    val error: UiText? = null,
    val localParticipant: ChatParticipantUi? = null,
    val isUserMenuOpen: Boolean = false,
    val showLogoutConfirmation: Boolean = false,
    val selectedChatId: String? = null,
    val isLoading: Boolean = false,
)