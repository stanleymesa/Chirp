package com.stanleymesa.chat.domain.chat

import com.stanleymesa.chat.domain.models.ChatParticipant
import com.stanleymesa.core.domain.util.DataError
import com.stanleymesa.core.domain.util.Result

interface ChatParticipantService {
    suspend fun searchParticipant(
        query: String
    ): Result<ChatParticipant, DataError.Remote>
}