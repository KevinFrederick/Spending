package com.kevinfreyap.data.mapper

import com.google.firebase.Timestamp
import com.kevinfreyap.data.source.local.model.PopulatedTransaction
import com.kevinfreyap.data.source.local.entity.TransactionEntity
import com.kevinfreyap.data.source.local.model.TransactionMath
import com.kevinfreyap.data.source.remote.firebase.TransactionFirestore
import com.kevinfreyap.domain.model.AppCurrency
import com.kevinfreyap.domain.model.Category
import com.kevinfreyap.domain.model.Transaction
import com.kevinfreyap.domain.model.TransactionMathWithRates
import com.kevinfreyap.domain.model.TransactionType
import com.kevinfreyap.domain.model.TransactionWithRates
import java.math.BigDecimal
import java.time.Instant

fun Transaction.toEntity(): TransactionEntity =
    TransactionEntity(
        id = id,
        name = name,
        amount = amount,
        currency = currency,
        type = type,
        categoryId = category.id,
        date = date,
        stringDate = stringDate,
        notes = notes,
        lastUpdated = lastUpdated,
        isSynced = isSynced
    )

fun TransactionFirestore.toEntity(): TransactionEntity =
    TransactionEntity(
        id = id,
        name = name,
        amount = amount.toBigDecimalOrNull() ?: BigDecimal.ZERO,
        currency = AppCurrency.valueOf(currency.uppercase()),
        type = TransactionType.valueOf(type),
        categoryId = categoryId,
        date = date?.let {
            Instant.ofEpochSecond(it.seconds, it.nanoseconds.toLong())
        } ?: Instant.now(),
        stringDate = stringDate,
        notes = notes,
        lastUpdated = lastUpdated,
        isSynced = true
    )

fun Transaction.toFirestore(): TransactionFirestore =
    TransactionFirestore(
        id = id,
        name = name,
        amount = amount.toPlainString(),
        currency = currency.name,
        type = type.name,
        categoryId = category.id,
        date = Timestamp(date.epochSecond, date.nano),
        stringDate = stringDate,
        notes = notes,
        lastUpdated = lastUpdated
    )

fun TransactionEntity.toFirestore(): TransactionFirestore =
    TransactionFirestore(
        id = id,
        name = name,
        amount = amount.toPlainString(),
        currency = currency.name,
        type = type.name,
        categoryId = categoryId,
        date = Timestamp(date.epochSecond, date.nano),
        stringDate = stringDate,
        notes = notes,
        lastUpdated = lastUpdated
    )

fun PopulatedTransaction.toDomain(): TransactionWithRates =
    TransactionWithRates(
        transaction = transaction.toDomain(),
        rates = rate?.toDomain()
    )

fun TransactionMath.toDomain(): TransactionMathWithRates =
    TransactionMathWithRates(
        amount = amount,
        currency = currency,
        type = type,
        category = Category.fromIdOrDefault(categoryId, type),
        date = date,
        stringDate = stringDate,
        rates = rate?.toDomain()
    )

private fun TransactionEntity.toDomain(): Transaction =
    Transaction(
        id = id,
        name = name,
        amount = amount,
        currency = currency,
        type = type,
        category = Category.fromIdOrDefault(categoryId, type),
        date = date,
        stringDate = stringDate,
        notes = notes,
        lastUpdated = lastUpdated,
        isSynced = isSynced
    )