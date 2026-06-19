package com.stanleymesa.core.data.mappers

import com.stanleymesa.core.data.dto.AuthInfoSerializable
import com.stanleymesa.core.data.dto.UserSerializable
import com.stanleymesa.core.domain.auth.AuthInfo
import com.stanleymesa.core.domain.auth.User

fun AuthInfoSerializable.toDomain(): AuthInfo {
    return AuthInfo(
        accessToken = accessToken,
        refreshToken = refreshToken,
        user = user.toDomain()
    )
}

fun UserSerializable.toDomain(): User {
    return User(
        id = id,
        email = email,
        username = username,
        hasVerifiedEmail = hasVerifiedEmail,
        profilePictureUrl = profilePictureUrl
    )
}