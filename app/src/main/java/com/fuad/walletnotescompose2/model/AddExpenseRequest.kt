package com.fuad.walletnotescompose2.model

data class AddExpenseRequest(
    val title: String,
    val amount: Int,
    val sources: String
)
