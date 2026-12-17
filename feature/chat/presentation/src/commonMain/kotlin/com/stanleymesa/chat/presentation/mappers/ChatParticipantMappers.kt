package com.stanleymesa.chat.presentation.mappers

import com.stanleymesa.chat.domain.models.ChatParticipant
import com.stanleymesa.core.designsystem.components.avatar.ChatParticipantUi

fun ChatParticipant.toUi(): ChatParticipantUi {
    return ChatParticipantUi(
        id = userId,
        username = username,
        initials = initials,
        imageUrl = profilePictureUrl
    )
}