package com.example.mvvm_test.services

import com.example.mvvm_test.domain.model.response.AllMailResp
import retrofit2.http.GET

interface ApiServices {

    @GET(ApiUrls.ALL_DATA)
    suspend fun getAllData(
    ): AllMailResp

}