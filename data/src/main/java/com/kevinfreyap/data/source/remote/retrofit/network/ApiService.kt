package com.kevinfreyap.data.source.remote.retrofit.network

import com.kevinfreyap.data.source.remote.retrofit.response.ExchangeRateResponseItem
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("v2/rates")
    suspend fun getCurrencyExchange(
        @Query("base") base: String,
        @Query("quotes") quotes: String? = null,
        @Query("date") date: String? = null
    ): List<ExchangeRateResponseItem>
}