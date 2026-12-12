package com.kevinfreyap.data.mapper

import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseUser
import com.kevinfreyap.data.source.remote.firebase.UserFirestore
import com.kevinfreyap.domain.model.AppCurrency
import com.kevinfreyap.domain.model.User

fun UserFirestore.toDomain(): User =
    User(
        uid = uid,
        email = email,
        displayName = name,
        photoUrl = photoUrl,
        hasPassword = hasPassword,
        currency = AppCurrency.valueOf(currency.uppercase())
    )

fun FirebaseUser.toFirestore(): UserFirestore {
    val hasPassword = providerData.any { userInfo ->
        userInfo.providerId == EmailAuthProvider.PROVIDER_ID
    }

    return UserFirestore(
        uid = uid,
        email = email ?: "",
        name = displayName ?: "",
        photoUrl = photoUrl.toString(),
        hasPassword = hasPassword,
    )
}