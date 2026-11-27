package com.example.isetb.tp2.maintenancetn

import retrofit2.Retrofit

object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8080/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .build()
            .create(ApiService::class.java)
    }
}
