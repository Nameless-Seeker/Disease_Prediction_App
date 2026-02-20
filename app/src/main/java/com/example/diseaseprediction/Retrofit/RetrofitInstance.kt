package com.example.diseaseprediction.Retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private const val BASE_URL = "https://diseaseprediction-3eeg.onrender.com/"
//    http://127.0.0.1:8000
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: Endpoints by lazy {
        retrofit.create(Endpoints::class.java)
    }
}