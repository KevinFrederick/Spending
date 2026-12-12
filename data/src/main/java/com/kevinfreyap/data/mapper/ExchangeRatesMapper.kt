package com.kevinfreyap.data.mapper

import com.kevinfreyap.data.source.local.entity.DailyRatesEntity
import com.kevinfreyap.data.source.remote.firebase.ExchangeRatesFirestore
import com.kevinfreyap.data.source.remote.retrofit.response.ExchangeRateResponseItem
import com.kevinfreyap.domain.model.AppCurrency
import com.kevinfreyap.domain.model.ExchangeRates
import kotlin.collections.associate
import kotlin.collections.first

fun DailyRatesEntity.toDomain(): ExchangeRates =
    ExchangeRates(
        dateKey = dateKey,
        baseCurrency = AppCurrency.valueOf(baseCurrency.uppercase()),
        rates = rates.mapKeys { [key, _] ->
            AppCurrency.valueOf(key.uppercase())
        }
    )

fun ExchangeRatesFirestore.toEntity(): DailyRatesEntity =
    DailyRatesEntity(
        dateKey = dateKey,
        baseCurrency = baseCurrency,
        rates = rates,
        lastUpdated = System.currentTimeMillis()
    )

fun List<ExchangeRateResponseItem>.toEntity(): DailyRatesEntity {
    val extracted = extractApiResponse(this)

    return DailyRatesEntity(
        dateKey = extracted.date,
        baseCurrency = extracted.baseCurrency,
        rates = extracted.rates,
        lastUpdated = System.currentTimeMillis()
    )
}

fun List<ExchangeRateResponseItem>.toFirestore(): ExchangeRatesFirestore {
    val extracted = extractApiResponse(this)

    return ExchangeRatesFirestore(
        dateKey = extracted.date,
        baseCurrency = extracted.baseCurrency,
        rates = extracted.rates
    )
}

private data class ApiResponseExtracted(
    val date: String,
    val baseCurrency: String,
    val rates: Map<String, Double>
)

private fun extractApiResponse(res: List<ExchangeRateResponseItem>): ApiResponseExtracted {
    val rateItem = res.first()

    return ApiResponseExtracted(
        date = rateItem.date,
        baseCurrency = rateItem.base,
        rates = res.associate { item ->
            item.quote.uppercase() to item.rate
        }
    )
}