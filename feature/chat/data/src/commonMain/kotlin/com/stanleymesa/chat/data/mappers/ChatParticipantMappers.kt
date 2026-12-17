package com.stanleymesa.chat.data.mappers

import com.stanleymesa.chat.data.dto.ChatParticipantDto
import com.stanleymesa.chat.domain.models.ChatParticipant

fun ChatParticipantDto.toDomain(): ChatParticipant {
    return ChatParticipant(
        userId = userId,
        username = username,
        profilePictureUrl = profilePictureUrl
    )
}