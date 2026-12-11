package com.kevinfreyap.data.source.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RawQuery
import androidx.room.Transaction
import androidx.room.Update
import androidx.sqlite.db.SimpleSQLiteQuery
import com.kevinfreyap.data.source.local.entity.DailyRatesEntity
import com.kevinfreyap.data.source.local.model.PopulatedTransaction
import com.kevinfreyap.data.source.local.entity.TransactionEntity
import com.kevinfreyap.data.source.local.model.TransactionMath
import kotlinx.coroutines.flow.Flow
import java.time.Instant

@Dao
interface TransactionDao {
    // Create
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllTransaction(transactions: List<TransactionEntity>)

    // Read
    @Transaction
    @RawQuery(observedEntities = [
        TransactionEntity::class,
        DailyRatesEntity::class
    ])
    fun getTransactions(rawQuery: SimpleSQLiteQuery): PagingSource<Int, PopulatedTransaction>

    @Query("SELECT * FROM transactions")
    suspend fun getAllTransactionsSnapshot(): List<TransactionEntity>

    @Transaction
    @Query("SELECT * FROM transactions ORDER BY date DESC LIMIT :limit")
    fun getLatestTransactions(limit: Int): Flow<List<PopulatedTransaction>>

    @Transaction
    @Query("SELECT * FROM transactions WHERE id = :transactionId")
    fun getTransactionById(transactionId: String): Flow<PopulatedTransaction?>

    // Update
    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)

    // Delete
    @Query("DELETE FROM transactions")
    suspend fun deleteAllTransactions()

    @Query("DELETE FROM transactions WHERE id = :transactionId")
    suspend fun deleteTransactionById(transactionId: String)

    @Query("DELETE FROM transactions WHERE id IN (:ids) AND isSynced = 1")
    suspend fun deleteSyncedTransactionsByIds(ids: List<String>)

    // Sync
    @Query("UPDATE transactions SET isSynced = 1 WHERE id = :id AND lastUpdated = :lastUpdated")
    suspend fun markAsSynced(id: String, lastUpdated: Long)

    // Check Rates
    @Query("""
        SELECT DISTINCT t.stringDate
        FROM transactions t
        LEFT JOIN daily_rates r ON t.stringDate = r.dateKey
        WHERE r.dateKey IS NULL
    """)
    fun getDatesOfMissingRates(): Flow<List<String>>

    // Summary
    @Transaction
    @Query("SELECT amount, currency, type, categoryId, date, stringDate FROM transactions")
    fun getAllTransactionsForBalance(): Flow<List<TransactionMath>>

    @Transaction
    @Query("SELECT amount, currency, type, categoryId, date, stringDate FROM transactions WHERE date >= :start AND date <= :end")
    fun getTransactionsByTimeFrame(start: Instant, end: Instant): Flow<List<TransactionMath>>
}