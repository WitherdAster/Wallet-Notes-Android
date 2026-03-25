package com.fuad.walletnotescompose2.model

data class LoginResponse(
    val status: String,
    val user_id: String?,
    val name: String?,
    val message: String?
)