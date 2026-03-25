package com.fuad.walletnotescompose2.model

data class NoteResponse(
    val status: String,
    val data: List<Note>
)
