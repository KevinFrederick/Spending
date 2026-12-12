package com.kevinfreyap.domain.usecase.currency

import com.kevinfreyap.domain.model.AppCurrency
import com.kevinfreyap.domain.model.ExchangeRates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode

class CalculateAmountBasedOnRatesUseCaseTest {

    private lateinit var useCase: CalculateAmountBasedOnRatesUseCase

    @Before
    fun setUp() {
        useCase = CalculateAmountBasedOnRatesUseCase()
    }

    private fun createSampleExchangeRates(): ExchangeRates {
        return ExchangeRates(
            dateKey = "2026-12-22",
            baseCurrency = AppCurrency.USD,
            rates = mapOf(
                AppCurrency.USD to 1.0,
                AppCurrency.EUR to 0.92393,
                AppCurrency.GBP to 0.77045,
                AppCurrency.AUD to 1.5283,
                AppCurrency.IDR to 18376.0,
                AppCurrency.SGD to 1.2948,
                AppCurrency.MYR to 4.1572,
                AppCurrency.THB to 33.926,
                AppCurrency.VND to 26030.0,
                AppCurrency.PHP to 64.076,
                AppCurrency.TWD to 33.072,
                AppCurrency.JPY to 161.33,
                AppCurrency.KRW to 1324.06,
                AppCurrency.CNY to 6.6735,
                AppCurrency.HKD to 7.8376
            )
        )
    }

    @Test
    fun testSameCurrencyConversionReturnsIdenticalAmount() {
        val amount = BigDecimal("150000")
        val result = useCase(
            amount = amount,
            sourceCurrency = AppCurrency.IDR,
            targetCurrency = AppCurrency.IDR,
            rates = null
        )

        assertEquals(amount, result)
    }

    @Test
    fun testDirectConversionUsdToIdr() {
        val exchangeRates = createSampleExchangeRates()
        val usdAmount = BigDecimal("100") // $100 USD

        val result = useCase(
            amount = usdAmount,
            sourceCurrency = AppCurrency.USD,
            targetCurrency = AppCurrency.IDR,
            rates = exchangeRates
        )

        assertNotNull(result)
        val expected = BigDecimal("1837600.0")
        assertEquals(0, expected.compareTo(result!!.setScale(1, RoundingMode.HALF_UP)))
    }

    @Test
    fun testCrossCurrencyConversionIdrToEur() {
        val exchangeRates = createSampleExchangeRates()
        // 18,376,000 IDR = 1,000 USD = 923.93 EUR
        val idrAmount = BigDecimal("18376000.0")

        val result = useCase(
            amount = idrAmount,
            sourceCurrency = AppCurrency.IDR,
            targetCurrency = AppCurrency.EUR,
            rates = exchangeRates
        )

        assertNotNull(result)
        val expectedEUR = BigDecimal("923.93")
        assertEquals(0, expectedEUR.compareTo(result!!.setScale(2, RoundingMode.HALF_UP)))
    }

    @Test
    fun testCrossCurrencyConversionSgdToJpy() {
        val exchangeRates = createSampleExchangeRates()
        // 129.48 SGD = 100 USD = 16,133 JPY
        val sgdAmount = BigDecimal("129.48")

        val result = useCase(
            amount = sgdAmount,
            sourceCurrency = AppCurrency.SGD,
            targetCurrency = AppCurrency.JPY,
            rates = exchangeRates
        )

        assertNotNull(result)
        val expectedJPY = BigDecimal("16133.00")
        assertEquals(0, expectedJPY.compareTo(result!!.setScale(2, RoundingMode.HALF_UP)))
    }

    @Test
    fun testNullRatesReturnsNull() {
        val result = useCase(
            amount = BigDecimal("100"),
            sourceCurrency = AppCurrency.USD,
            targetCurrency = AppCurrency.IDR,
            rates = null
        )

        assertNull(result)
    }

    @Test
    fun testMissingCurrencyRateReturnsNull() {
        val partialRates = ExchangeRates(
            dateKey = "2026-11-26",
            baseCurrency = AppCurrency.USD,
            rates = mapOf(
                AppCurrency.USD to 1.0,
                AppCurrency.EUR to 0.925
            )
        )

        val result = useCase(
            amount = BigDecimal("100"),
            sourceCurrency = AppCurrency.USD,
            targetCurrency = AppCurrency.IDR,
            rates = partialRates
        )

        assertNull(result)
    }
}
