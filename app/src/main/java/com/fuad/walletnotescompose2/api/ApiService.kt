package com.fuad.walletnotescompose2.api

import com.fuad.walletnotescompose2.model.AddExpenseRequest
import com.fuad.walletnotescompose2.model.AddNoteResponse
import com.fuad.walletnotescompose2.model.LoginRequest
import com.fuad.walletnotescompose2.model.LoginResponse
import com.fuad.walletnotescompose2.model.NoteResponse
import com.fuad.walletnotescompose2.model.RegisterRequest
import com.fuad.walletnotescompose2.model.SummaryResponse
import com.fuad.walletnotescompose2.model.UpdateExpenseRequest
import com.fuad.walletnotescompose2.response.RegisterResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    //Ambil data pengeluaran
    @GET("expenses")
    fun getExpenses(
        @Header("Authorization") token: String
    ): Call<NoteResponse>

    //Ambil ringkasan pengeluaran
    @GET("expenses/summary")
    fun getSummary(
        @Header("Authorization") token: String
    ): Call<SummaryResponse>

    //Nambah data pengeluaran (Node.js Backend - JSON)
    @POST("expenses")
    fun addExpense(
        @Header("Authorization") token: String,
        @Body request: AddExpenseRequest
    ): Call<AddNoteResponse>

    //Update data pengeluaran (Node.js Backend - JSON)
    @PUT("expenses/{id}")
    fun updateExpense(
        @Header("Authorization") token: String,
        @Path("id") id: String,
        @Body request: UpdateExpenseRequest
    ): Call<AddNoteResponse>

    //Hapus data pengeluaran (Node.js Backend)
    @DELETE("expenses/{id}")
    fun deleteExpense(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Call<AddNoteResponse>

    //Nambah data pengeluaran (Legacy PHP)
    @FormUrlEncoded
    @POST("walletnotes-api/notes/add_note.php")
    fun addNote(
        @Field("user_id") userId: String,
        @Field("title") title: String,
        @Field("amount") amount: String,
        @Field("sources") sources: String
    ): Call<AddNoteResponse>

    //Update data pengeluaran (Legacy PHP)
    @FormUrlEncoded
    @POST("walletnotes-api/notes/update_note.php")
    fun updateNote(
        @Field("id_notes") id: String,
        @Field("title") title: String,
        @Field("amount") amount: String,
        @Field("sources") sources: String
    ): Call<AddNoteResponse>

    //Hapus data pengeluaran (Legacy PHP)
    @FormUrlEncoded
    @POST("walletnotes-api/notes/delete_note.php")
    fun deleteNote(
        @Field("id_notes") id: String
    ): Call<AddNoteResponse>

    //Login authentication
    @POST("login")
    fun login(
        @Body request: LoginRequest
    ): Call<LoginResponse>

    //Register
    @POST("register")
    fun register(
        @Body request: RegisterRequest
    ): Call<RegisterResponse>

}
