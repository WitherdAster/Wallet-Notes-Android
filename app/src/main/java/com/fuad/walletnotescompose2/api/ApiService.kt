package com.fuad.walletnotescompose2.api

import com.fuad.walletnotescompose2.model.AddNoteResponse
import com.fuad.walletnotescompose2.model.LoginResponse
import com.fuad.walletnotescompose2.model.NoteResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {

    //Ambil data pengeluaran
    @GET("walletnotes-api/get_notes_filter.php")
    fun getNotes(
        @Query("user_id") userId: String,
        @Query("filter") filter: String
    ): Call<NoteResponse>

    //Nambah data pengeluaran
    @FormUrlEncoded
    @POST("walletnotes-api/notes/add_note.php")
    fun addNote(
        @Field("user_id") userId: String,
        @Field("title") title: String,
        @Field("amount") amount: String,
        @Field("sources") sources: String
    ): Call<AddNoteResponse>

    //Update data pengeluaran
    @FormUrlEncoded
    @POST("walletnotes-api/notes/update_note.php")
    fun updateNote(
        @Field("id_notes") id: String,
        @Field("title") title: String,
        @Field("amount") amount: String,
        @Field("sources") sources: String
    ): Call<AddNoteResponse>

    //Hapus data pengeluaran
    @FormUrlEncoded
    @POST("walletnotes-api/notes/delete_note.php")
    fun deleteNote(
        @Field("id_notes") id: String
    ): Call<AddNoteResponse>

    //Login authentication
    @FormUrlEncoded
    @POST("walletnotes-api/auth/login.php")
    fun login(
        @Field("phone") phone: String,
        @Field("password") password: String
    ): Call<LoginResponse>

    //Register
    @FormUrlEncoded
    @POST("walletnotes-api/auth/register.php")
    fun register(
        @Field("name") name: String,
        @Field("phone") phone: String,
        @Field("password") password: String
    ): Call<LoginResponse>


}
