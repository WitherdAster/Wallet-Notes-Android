package com.fuad.walletnotescompose2.api

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
//import okhttp3.logging.HttpLoggingInterceptor

object RetrofitClient {

    private const val BASE_URL = "https://walletnotes-production.up.railway.app/api/"

//    // 1. Buat Interceptor untuk melihat log API
//    private val logging = HttpLoggingInterceptor().apply {
//        level = HttpLoggingInterceptor.Level.BODY
//    }
//
//    // 2. Masukkan ke OkHttpClient
//    private val client = OkHttpClient.Builder()
//        .addInterceptor(logging)
//        .build()

    // 🔥 Set Lenient agar Retrofit lebih toleran terhadap JSON yang "kotor"
    private val gson = GsonBuilder()
        .setLenient()
        .create()

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
//            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService::class.java)
    }
}
