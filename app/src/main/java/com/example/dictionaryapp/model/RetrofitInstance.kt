package com.example.dictionaryapp.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// this object is responsible for providing a single instance of retrofit that we can use throughout the application
object RetrofitInstance {
    private const val BASE_URL = "https://api.dictionaryapi.dev/"

    val api: DictionaryAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DictionaryAPI::class.java)
    }
}
