package com.fuad.walletnotescompose2.viewmodel

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.fuad.walletnotescompose2.api.RetrofitClient
import com.fuad.walletnotescompose2.model.AddExpenseRequest
import com.fuad.walletnotescompose2.model.AddNoteResponse
import com.fuad.walletnotescompose2.model.Note
import com.fuad.walletnotescompose2.model.NoteResponse
import com.fuad.walletnotescompose2.model.SummaryData
import com.fuad.walletnotescompose2.model.SummaryResponse
import com.fuad.walletnotescompose2.model.UpdateExpenseRequest
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardViewModel : ViewModel() {

    var notes by mutableStateOf<List<Note>>(emptyList())
    var selectedFilter by mutableStateOf("1D")
    var isLoading by mutableStateOf(false)
    
    var summaryData by mutableStateOf<SummaryData?>(null)

    fun loadNotes(token: String) {
        isLoading = true
        RetrofitClient.instance
            .getExpenses("Bearer $token")
            .enqueue(object : Callback<NoteResponse> {
                override fun onResponse(call: Call<NoteResponse>, response: Response<NoteResponse>) {
                    isLoading = false
                    if (response.isSuccessful) {
                        notes = response.body()?.data ?: emptyList()
                    } else {
                        Log.e("API_ERROR", "Response gagal: ${response.code()}")
                    }
                }
                override fun onFailure(call: Call<NoteResponse>, t: Throwable) {
                    isLoading = false
                    Log.e("API_FAIL", "Error: ${t.message}")
                }
            })
    }

    fun loadSummary(token: String) {
        RetrofitClient.instance
            .getSummary("Bearer $token")
            .enqueue(object : Callback<SummaryResponse> {
                override fun onResponse(call: Call<SummaryResponse>, response: Response<SummaryResponse>) {
                    if (response.isSuccessful) {
                        summaryData = response.body()?.data
                    }
                }
                override fun onFailure(call: Call<SummaryResponse>, t: Throwable) {
                    Log.e("SUMMARY_ERROR", t.message ?: "Unknown error")
                }
            })
    }

    fun getTotalByFilter(): Int {
        return when (selectedFilter) {
            "1D" -> summaryData?.today ?: 0
            "1M" -> summaryData?.this_month ?: 0
            else -> summaryData?.total ?: 0 // Default to total for 1W or unknown
        }
    }

    fun getChartData(): List<Float> {
        if (notes.isEmpty()) return emptyList()

        val dailyTotals = notes.groupBy { it.created_at.split("T").first() }
            .mapValues { entry -> 
                entry.value.sumOf { it.amount }.toFloat()
            }

        return dailyTotals.toSortedMap()
            .values
            .toList()
            .takeLast(7)
    }

    fun addExpense(token: String, title: String, amount: String, sources: String, onSuccess: () -> Unit) {
        val amountInt = amount.toIntOrNull() ?: 0
        val request = AddExpenseRequest(title, amountInt, sources)
        
        RetrofitClient.instance.addExpense("Bearer $token", request)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) {
                        onSuccess()
                    }
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("ADD_EXPENSE", "FAIL: ${t.message}")
                }
            })
    }

    fun updateExpense(token: String, id: String, title: String, amount: String, onSuccess: () -> Unit) {
        val amountInt = amount.toIntOrNull() ?: 0
        val request = UpdateExpenseRequest(title, amountInt)

        RetrofitClient.instance.updateExpense("Bearer $token", id, request)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) {
                        onSuccess()
                    }
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("UPDATE_EXPENSE", "FAIL: ${t.message}")
                }
            })
    }

    fun deleteExpense(token: String, id: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.deleteExpense("Bearer $token", id)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) {
                        onSuccess()
                    }
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("DELETE_EXPENSE", "FAIL: ${t.message}")
                }
            })
    }

    // Legacy methods kept for compatibility if needed
    fun addNote(userId: String, title: String, amount: String, sources: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.addNote(userId, title, amount, sources).enqueue(object : Callback<AddNoteResponse> {
            override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) { if (response.isSuccessful) onSuccess() }
            override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) { Log.e("ADD_NOTE", "FAIL: ${t.message}") }
        })
    }

    fun updateNote(id: String, title: String, amount: String, sources: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.updateNote(id, title, amount, sources).enqueue(object : Callback<AddNoteResponse> {
            override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) { if (response.isSuccessful) onSuccess() }
            override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) { Log.e("UPDATE_NOTE", t.message.toString()) }
        })
    }

    fun deleteNote(id: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.deleteNote(id).enqueue(object : Callback<AddNoteResponse> {
            override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) { if (response.isSuccessful) onSuccess() }
            override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) { Log.e("DELETE_NOTE", t.message.toString()) }
        })
    }
}
