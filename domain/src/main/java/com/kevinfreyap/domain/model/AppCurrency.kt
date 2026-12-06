package com.kevinfreyap.domain.model

enum class AppCurrency (
    val displayName: String,
    val displayCodeName: String,
    val isFraction: Boolean
) {
    USD(
        displayName = "US Dollar (US$)",
        displayCodeName = "USD • US Dollar",
        isFraction = true
    ),
    EUR(
        displayName = "Euro (€)",
        displayCodeName = "EUR • Euro",
        isFraction = true
    ),
    GBP(
        displayName = "British Pound (£)",
        displayCodeName = "GBP • British Pound",
        isFraction = true
    ),
    AUD(
        displayName = "Australian Dollar (AU$)",
        displayCodeName = "AUD • Australian Dollar",
        isFraction = true
    ),
    IDR (
        displayName = "Indonesian Rupiah (Rp)",
        displayCodeName = "IDR • Indonesian Rupiah",
        isFraction = false
    ),
    SGD(
        displayName = "Singapore Dollar (SG$)",
        displayCodeName = "SGD • Singapore Dollar",
        isFraction = true
    ),
    MYR (
        displayName = "Malaysian Ringgit (RM)",
        displayCodeName = "MYR • Malaysian Ringgit",
        isFraction = true
    ),
    THB(
        displayName = "Thai Baht (฿)",
        displayCodeName = "THB • Thai Baht",
        isFraction = true
    ),
    VND(
        displayName = "Vietnamese Dong (₫)",
        displayCodeName = "VND • Vietnamese Dong",
        isFraction = false
    ),
    PHP(
        displayName = "Philippine Peso (₱)",
        displayCodeName = "PHP • Philippine Peso",
        isFraction = true
    ),
    TWD (
        displayName = "Taiwan Dollar (NT$)",
        displayCodeName = "TWD • Taiwan Dollar",
        isFraction = true
    ),
    JPY(
        displayName = "Japanese Yen (JP¥)",
        displayCodeName = "JPY • Japanese Yen",
        isFraction = false
    ),
    KRW(
        displayName = "South Korean Won (₩)",
        displayCodeName = "KRW • South Korean Won",
        isFraction = false
    ),
    CNY(
        displayName = "Chinese Yuan (CN¥)",
        displayCodeName = "CNY • Chinese Yuan",
        isFraction = true
    ),
    HKD(
        displayName = "Hong Kong Dollar (HK$)",
        displayCodeName = "HKD • Hong Kong Dollar",
        isFraction = true
    );
    val decimalPlaces: Int
        get() = if (isFraction) 2 else 0

    companion object {
        val DEFAULT = IDR
    }
}