package com.saloni.pockettrack.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.saloni.pockettrack.data.AppDatabase
import com.saloni.pockettrack.data.BudgetEntity
import com.saloni.pockettrack.data.TransactionEntity
import com.saloni.pockettrack.data.TransactionRepository
import com.saloni.pockettrack.data.TransactionRepositoryImpl
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PocketTrackUiState(
    val transactions: List<TransactionEntity> = emptyList(),
    val budget: BudgetEntity? = null,
    val totalExpensePaise: Long = 0L,
    val totalIncomePaise: Long = 0L,
    val remainingBudgetPaise: Long = 0L,
)

class PocketTrackViewModel(
    private val repository: TransactionRepository,
) : ViewModel() {

    val uiState: StateFlow<PocketTrackUiState> = combine(
        repository.observeAllTransactions(),
        repository.observeBudget(),
    ) { transactions, budget ->
        val totalExpense = transactions
            .filter { it.type.equals("EXPENSE", ignoreCase = true) }
            .sumOf { it.amountPaise }

        val totalIncome = transactions
            .filter { it.type.equals("INCOME", ignoreCase = true) }
            .sumOf { it.amountPaise }

        val budgetAmount = budget?.amountPaise ?: 0L
        val remainingBudget = budgetAmount - totalExpense

        PocketTrackUiState(
            transactions = transactions,
            budget = budget,
            totalExpensePaise = totalExpense,
            totalIncomePaise = totalIncome,
            remainingBudgetPaise = remainingBudget,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PocketTrackUiState(),
    )

    fun addTransaction(
        title: String,
        amountPaise: Long,
        type: String,
        category: String,
        note: String = "",
        dateMillis: Long = System.currentTimeMillis(),
    ) {
        viewModelScope.launch {
            val transaction = TransactionEntity(
                title = title,
                amountPaise = amountPaise,
                type = type,
                category = category,
                note = note,
                dateMillis = dateMillis,
            )
            repository.insertTransaction(transaction)
        }
    }

    fun addTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            repository.insertTransaction(transaction)
        }
    }

    fun deleteTransaction(id: Long) {
        viewModelScope.launch {
            repository.deleteTransactionById(id)
        }
    }

    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            repository.deleteTransactionById(transaction.id)
        }
    }

    fun saveBudget(amountPaise: Long) {
        viewModelScope.launch {
            val budget = BudgetEntity(id = 1, amountPaise = amountPaise)
            repository.saveBudget(budget)
        }
    }

    fun saveBudget(budget: BudgetEntity) {
        viewModelScope.launch {
            repository.saveBudget(budget)
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val db = AppDatabase.getDatabase(context.applicationContext)
                val repository = TransactionRepositoryImpl(db.transactionDao())
                return PocketTrackViewModel(repository) as T
            }
        }
    }
}
