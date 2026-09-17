package com.stanleymesa.core.data.auth

import com.stanleymesa.core.data.dto.AuthInfoSerializable
import com.stanleymesa.core.data.dto.requests.EmailRequest
import com.stanleymesa.core.data.dto.requests.LoginRequest
import com.stanleymesa.core.data.dto.requests.RegisterRequest
import com.stanleymesa.core.data.dto.requests.ResetPasswordRequest
import com.stanleymesa.core.data.mappers.toDomain
import com.stanleymesa.core.data.networking.get
import com.stanleymesa.core.data.networking.post
import com.stanleymesa.core.domain.auth.AuthInfo
import com.stanleymesa.core.domain.auth.AuthService
import com.stanleymesa.core.domain.util.DataError
import com.stanleymesa.core.domain.util.EmptyResult
import com.stanleymesa.core.domain.util.Result
import com.stanleymesa.core.domain.util.map
import io.ktor.client.HttpClient

class KtorAuthService(
    private val httpClient: HttpClient
) : AuthService {

    override suspend fun login(
        email: String,
        password: String
    ): Result<AuthInfo, DataError.Remote> {
        return httpClient.post<LoginRequest, AuthInfoSerializable>(
            route = "/auth/login",
            body = LoginRequest(
                email = email,
                password = password
            )
        ).map { authInfoSerializable ->
            authInfoSerializable.toDomain()
        }
    }

    override suspend fun register(
        email: String,
        username: String,
        password: String
    ): EmptyResult<DataError.Remote> {
        return httpClient.post(
            route = "/auth/register",
            body = RegisterRequest(
                email = email,
                username = username,
                password = password
            )
        )
    }

    override suspend fun resendVerificationEmail(email: String): EmptyResult<DataError.Remote> {
        return httpClient.post(
            route = "/auth/resend-verification",
            body = EmailRequest(
                email = email,
            )
        )
    }

    override suspend fun verifyEmail(token: String): EmptyResult<DataError.Remote> {
        return httpClient.get(
            route = "/auth/verify",
            queryParams = mapOf("token" to token)
        )
    }

    override suspend fun forgotPassword(email: String): EmptyResult<DataError.Remote> {
        return httpClient.post<EmailRequest, Unit>(
            route = "/auth/forgot-password",
            body = EmailRequest(email)
        )
    }

    override suspend fun resetPassword(
        newPassword: String,
        token: String
    ): EmptyResult<DataError.Remote> {
        return httpClient.post(
            route = "/auth/reset-password",
            body = ResetPasswordRequest(
                newPassword = newPassword,
                token = token
            )
        )
    }
}