package com.stanleymesa.chat.presentation.model

import com.stanleymesa.chat.domain.models.ChatMessage
import com.stanleymesa.chat.domain.models.ChatParticipant
import com.stanleymesa.core.designsystem.components.avatar.ChatParticipantUi
import kotlin.time.Instant

data class ChatUi(
    val id: String,
    val localParticipant: ChatParticipantUi,
    val otherParticipants: List<ChatParticipantUi>,
    val lastMessage: ChatMessage?,
    val lastMessageSenderUsername: String?
)
