package com.saloni.pockettrack.data

import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun observeAllTransactions(): Flow<List<TransactionEntity>>
    suspend fun insertTransaction(transaction: TransactionEntity)
    suspend fun deleteTransactionById(id: Long)
    fun observeBudget(): Flow<BudgetEntity?>
    suspend fun saveBudget(budget: BudgetEntity)
}

class TransactionRepositoryImpl(
    private val dao: TransactionDao,
) : TransactionRepository {

    override fun observeAllTransactions(): Flow<List<TransactionEntity>> {
        return dao.observeAll()
    }

    override suspend fun insertTransaction(transaction: TransactionEntity) {
        dao.insert(transaction)
    }

    override suspend fun deleteTransactionById(id: Long) {
        dao.deleteById(id)
    }

    override fun observeBudget(): Flow<BudgetEntity?> {
        return dao.observeBudget()
    }

    override suspend fun saveBudget(budget: BudgetEntity) {
        dao.saveBudget(budget)
    }
}
