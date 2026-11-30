package com.kevinfreyap.jetspending.ui.screen.settings.state

data class ProfileCardState(
    val imageUrl: String? = null,
    val name: String = "",
    val email: String = "",
    val isGuestUser: Boolean = false
)
