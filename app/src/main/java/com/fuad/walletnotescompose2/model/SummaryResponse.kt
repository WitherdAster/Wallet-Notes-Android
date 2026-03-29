package com.fuad.walletnotescompose2.model

data class SummaryResponse(
    val message: String,
    val data: SummaryData
)

data class SummaryData(
    val total: Int,
    val today: Int,
    val this_month: Int,
    val total_transactions: Int
)
