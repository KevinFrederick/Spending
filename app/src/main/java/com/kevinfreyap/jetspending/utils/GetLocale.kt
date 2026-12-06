package com.kevinfreyap.jetspending.utils

import com.kevinfreyap.domain.model.AppCurrency
import java.util.Locale
import java.util.Locale.Builder
import java.util.Locale.US

fun AppCurrency.getLocale(): Locale {
    return when(this) {
        AppCurrency.USD -> {
            US
        }
        AppCurrency.IDR -> {
            Builder()
                .setLanguage("id")
                .setRegion("ID")
                .build()
        }
        AppCurrency.EUR -> {
            Builder()
                .setLanguage("de")
                .setRegion("DE")
                .build()
        }
        AppCurrency.GBP -> {
            Locale.UK
        }
        AppCurrency.TWD -> {
            Builder()
                .setLanguage("zh")
                .setRegion("TW")
                .build()
        }
        AppCurrency.SGD -> {
            Builder()
                .setLanguage("en")
                .setRegion("SG")
                .build()
        }
        AppCurrency.MYR -> {
            Builder()
                .setLanguage("ms")
                .setRegion("MY")
                .build()
        }
        AppCurrency.JPY -> {
            Builder()
                .setLanguage("ja")
                .setRegion("JP")
                .build()
        }
        AppCurrency.AUD -> {
            Builder()
                .setLanguage("en")
                .setRegion("AU")
                .build()
        }
        AppCurrency.KRW -> {
            Locale.KOREA
        }
        AppCurrency.CNY -> {
            Locale.CHINA
        }
        AppCurrency.HKD -> {
            Builder()
                .setLanguage("zh")
                .setRegion("HK")
                .build()
        }
        AppCurrency.THB -> {
            Builder()
                .setLanguage("th")
                .setRegion("TH")
                .build()
        }
        AppCurrency.VND -> {
            Builder()
                .setLanguage("vi")
                .setRegion("VN")
                .build()
        }
        AppCurrency.PHP -> {
            Builder()
                .setLanguage("en")
                .setRegion("PH")
                .build()
        }
    }
}