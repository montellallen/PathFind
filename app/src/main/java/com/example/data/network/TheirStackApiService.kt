package com.example.data.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface TheirStackApiService {
    @POST("v1/jobs/search")
    suspend fun searchJobs(
        @Header("Authorization") authorization: String,
        @Body request: TheirStackJobSearchRequest,
    ): Response<TheirStackJobSearchResponse>
}
