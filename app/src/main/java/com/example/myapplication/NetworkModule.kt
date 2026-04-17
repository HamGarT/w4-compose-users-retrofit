package com.example.myapplication

object NetworkModule {
    val api: ApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl("https://69e18435b1cb62b9f316e8fa.mockapi.io/api/v1/")
            .addConverterFactory(
                retrofit2.converter.gson.GsonConverterFactory.create()
            )
            .build()
            .create(ApiService::class.java)
    }
}