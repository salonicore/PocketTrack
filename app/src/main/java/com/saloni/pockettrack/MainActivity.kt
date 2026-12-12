package com.saloni.pockettrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.saloni.pockettrack.ui.PocketTrackViewModel
import com.saloni.pockettrack.ui.dialogs.AddTransactionDialog
import com.saloni.pockettrack.ui.screens.ActivityScreen
import com.saloni.pockettrack.ui.screens.BudgetScreen
import com.saloni.pockettrack.ui.screens.HomeScreen
import com.saloni.pockettrack.ui.screens.ReportsScreen
import com.saloni.pockettrack.ui.theme.PocketTrackTheme

enum class PocketTrackDestination(
    val title: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    ACTIVITY("Activity", Icons.Default.List),
    BUDGET("Budget", Icons.Default.AccountBalanceWallet),
    REPORTS("Reports", Icons.Default.PieChart),
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketTrackTheme {
                PocketTrackApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PocketTrackApp(
    viewModel: PocketTrackViewModel = viewModel(
        factory = PocketTrackViewModel.factory(LocalContext.current),
    ),
) {
    val uiState by viewModel.uiState.collectAsState()
    var currentDestination by remember { mutableStateOf(PocketTrackDestination.HOME) }
    var showAddDialog by remember { mutableStateOf(false) }

    androidx.compose.runtime.LaunchedEffect(uiState.transactions) {
        if (uiState.transactions.isEmpty()) {
            viewModel.saveBudget(5000000L) // ₹50,000 budget
            viewModel.addTransaction("Monthly Salary", 7500000L, "INCOME", "Salary", "October Salary")
            viewModel.addTransaction("Grocery Shopping", 450000L, "EXPENSE", "Food & Dining", "Supermarket")
            viewModel.addTransaction("Electricity Bill", 220000L, "EXPENSE", "Bills & Utilities", "Power bill")
            viewModel.addTransaction("Fuel / Gas", 180000L, "EXPENSE", "Transport", "Petrol fill up")
            viewModel.addTransaction("Dinner Out", 150000L, "EXPENSE", "Food & Dining", "Restaurant")
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "PocketTrack - ${currentDestination.title}",
                        fontWeight = FontWeight.Bold,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
        bottomBar = {
            NavigationBar {
                PocketTrackDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentDestination == destination,
                        onClick = { currentDestination = destination },
                        icon = { Icon(imageVector = destination.icon, contentDescription = destination.title) },
                        label = { Text(destination.title) },
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Transaction")
            }
        },
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        when (currentDestination) {
            PocketTrackDestination.HOME -> {
                HomeScreen(
                    uiState = uiState,
                    onSeeAllClick = { currentDestination = PocketTrackDestination.ACTIVITY },
                    modifier = modifier,
                )
            }

            PocketTrackDestination.ACTIVITY -> {
                ActivityScreen(
                    uiState = uiState,
                    onDeleteTransaction = { viewModel.deleteTransaction(it) },
                    modifier = modifier,
                )
            }

            PocketTrackDestination.BUDGET -> {
                BudgetScreen(
                    uiState = uiState,
                    onSaveBudget = { viewModel.saveBudget(it) },
                    modifier = modifier,
                )
            }

            PocketTrackDestination.REPORTS -> {
                ReportsScreen(
                    uiState = uiState,
                    modifier = modifier,
                )
            }
        }

        if (showAddDialog) {
            AddTransactionDialog(
                onDismissRequest = { showAddDialog = false },
                onConfirm = { title, amountPaise, type, category, note ->
                    viewModel.addTransaction(
                        title = title,
                        amountPaise = amountPaise,
                        type = type,
                        category = category,
                        note = note,
                    )
                    showAddDialog = false
                },
            )
        }
    }
}
