package com.kevinfreyap.data.source.remote.retrofit.response

import com.google.gson.annotations.SerializedName

data class ExchangeRateResponseItem(

	@field:SerializedName("date")
	val date: String,

	@field:SerializedName("quote")
	val quote: String,

	@field:SerializedName("rate")
	val rate: Double,

	@field:SerializedName("base")
	val base: String
)
