package com.fuad.walletnotescompose2.model

data class Note(
    val id_notes: Int,
    val title: String,
    val amount: Int,
    val sources: String,
    val created_at: String
)
