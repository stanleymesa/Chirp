package com.stanleymesa.chat.data.chat

import com.stanleymesa.chat.data.dto.ChatDto
import com.stanleymesa.chat.data.dto.request.CreateChatRequest
import com.stanleymesa.chat.data.mappers.toDomain
import com.stanleymesa.chat.domain.chat.ChatService
import com.stanleymesa.chat.domain.models.Chat
import com.stanleymesa.core.data.networking.post
import com.stanleymesa.core.domain.util.DataError
import com.stanleymesa.core.domain.util.Result
import com.stanleymesa.core.domain.util.map
import io.ktor.client.HttpClient

class KtorChatService(
    private val httpClient: HttpClient
): ChatService {

    override suspend fun createChat(otherUserIds: List<String>): Result<Chat, DataError.Remote> {
        return httpClient.post<CreateChatRequest, ChatDto>(
            route = "/chat",
            body = CreateChatRequest(
                otherUserIds = otherUserIds
            )
        ).map { it.toDomain() }
    }
}