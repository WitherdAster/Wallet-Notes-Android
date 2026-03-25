package com.fuad.walletnotescompose2.viewmodel

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.fuad.walletnotescompose2.api.RetrofitClient
import com.fuad.walletnotescompose2.model.AddNoteResponse
import com.fuad.walletnotescompose2.model.Note
import com.fuad.walletnotescompose2.model.NoteResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardViewModel : ViewModel() {

    var notes by mutableStateOf<List<Note>>(emptyList())
    var selectedFilter by mutableStateOf("1W")

    fun loadNotes(userId: String) {
        RetrofitClient.instance
            .getNotes(userId, selectedFilter)
            .enqueue(object : Callback<NoteResponse> {
                override fun onResponse(call: Call<NoteResponse>, response: Response<NoteResponse>) {
                    if (response.isSuccessful) {
                        notes = response.body()?.data ?: emptyList()
                        Log.d("API_SUCCESS", "Jumlah data: ${notes.size}")
                    } else {
                        Log.e("API_ERROR", "Response gagal")
                    }
                }
                override fun onFailure(call: Call<NoteResponse>, t: Throwable) {
                    Log.e("API_FAIL", "Error: ${t.message}")
                }
            })
    }

    fun getTotal(): Int {
        return notes.sumOf { parseAmountToInt(it.amount) }
    }

    private fun parseAmountToInt(amount: String): Int {
        return amount.replace(".", "").replace(",", "").replace("Rp", "").trim().toIntOrNull() ?: 0
    }

    // 🔥 FIXED: 1 Bar = Total Transaksi 1 Hari (Urutan Kronologis)
    fun getChartData(): List<Float> {
        if (notes.isEmpty()) return emptyList()

        // 1. Kelompokkan & Jumlahkan per tanggal (YYYY-MM-DD)
        val dailyTotals = notes.groupBy { it.created_at.split("T").first() }
            .mapValues { entry -> 
                entry.value.sumOf { parseAmountToInt(it.amount) }.toFloat() 
            }

        // 2. Urutkan berdasarkan tanggal (Key) dan ambil 7 hari terakhir
        return dailyTotals.toSortedMap()
            .values
            .toList()
            .takeLast(7)
    }

    fun addNote(userId: String, title: String, amount: String, sources: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.addNote(userId, title, amount, sources)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) onSuccess()
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("ADD_NOTE", "FAIL: ${t.message}")
                }
            })
    }

    fun updateNote(id: String, title: String, amount: String, sources: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.updateNote(id, title, amount, sources)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) onSuccess()
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("UPDATE_NOTE", t.message.toString())
                }
            })
    }

    fun deleteNote(id: String, onSuccess: () -> Unit) {
        RetrofitClient.instance.deleteNote(id)
            .enqueue(object : Callback<AddNoteResponse> {
                override fun onResponse(call: Call<AddNoteResponse>, response: Response<AddNoteResponse>) {
                    if (response.isSuccessful) onSuccess()
                }
                override fun onFailure(call: Call<AddNoteResponse>, t: Throwable) {
                    Log.e("DELETE_NOTE", t.message.toString())
                }
            })
    }
}
