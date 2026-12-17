package com.stanleymesa.chat.data.chat

import com.stanleymesa.chat.data.dto.ChatParticipantDto
import com.stanleymesa.chat.data.mappers.toDomain
import com.stanleymesa.chat.domain.chat.ChatParticipantService
import com.stanleymesa.chat.domain.models.ChatParticipant
import com.stanleymesa.core.data.networking.get
import com.stanleymesa.core.domain.util.DataError
import com.stanleymesa.core.domain.util.Result
import com.stanleymesa.core.domain.util.map
import io.ktor.client.HttpClient

class KtorChatParticipantService(
    private val httpClient: HttpClient
): ChatParticipantService {

    override suspend fun searchParticipant(query: String): Result<ChatParticipant, DataError.Remote> {
        return httpClient.get<ChatParticipantDto>(
            route = "/participants",
            queryParams = mapOf(
                "query" to query
            )
        ).map { it.toDomain() }
    }
}