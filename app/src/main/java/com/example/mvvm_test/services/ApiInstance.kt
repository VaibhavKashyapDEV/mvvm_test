package com.example.mvvm_test.services

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ApiInstance {
    companion object {
        private val retrofitBuilder =
            Retrofit.Builder()
                .baseUrl("https://api.foursquare.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .client(OkHttpClient.Builder().build())
                .build()

        fun <T> createService(serviceClass : Class<T>) : T {
            return retrofitBuilder.create(serviceClass)
        }

    }
}