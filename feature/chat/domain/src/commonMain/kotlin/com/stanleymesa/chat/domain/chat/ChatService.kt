package com.stanleymesa.chat.domain.chat

import com.stanleymesa.chat.domain.models.Chat
import com.stanleymesa.core.domain.util.DataError
import com.stanleymesa.core.domain.util.Result

interface ChatService {
    suspend fun createChat(
        otherUserIds: List<String>
    ): Result<Chat, DataError.Remote>
}