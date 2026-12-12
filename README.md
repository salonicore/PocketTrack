# 📱 PocketTrack — Personal Expense & Budget Tracker

[![Android](https://img.shields.io/badge/Platform-Android-green.svg?style=flat&logo=android)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin%202.2-purple.svg?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose%20%2F%20Material3-blue.svg?style=flat&logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM%20%2B%20Repository-orange.svg)](https://developer.android.com/topic/architecture)
[![Database](https://img.shields.io/badge/Database-Room%20DB-red.svg)](https://developer.android.com/training/data-storage/room)

**PocketTrack** is a native, offline-first personal finance tracking application for Android built with **Kotlin**, **Jetpack Compose**, and **Material Design 3**. It empowers users to track income and expenses, set monthly spending limits, observe visual budget progress, and analyze category-based expense breakdowns through reactive, real-time dashboards.

Built following Google's **Recommended Modern Android Architecture (MVVM + Repository Pattern)**, **Room Database**, and **Kotlin Coroutines/Flows**.

---

## 📱 App Interfaces & Screenshots

| Interface | Screenshot | Description & Technical Notes |
| :--- | :---: | :--- |
| **1. Home Dashboard** | <img src="screenshots/1_home_screen.png" width="220" /> | **Overview & Summary Cards**<br>• Displays live calculated total balance, total income, and total expenses.<br>• Real-time monthly budget progress bar showing spent percentage and remaining balance.<br>• List of recent transactions with quick navigation to full history. |
| **2. Transaction Activity** | <img src="screenshots/2_activity_screen.png" width="220" /> | **Full History & Filtering**<br>• Chronological list of all user transactions.<br>• Interactive filter chips (*All, Expenses, Income*) with live count badge.<br>• One-tap deletion per transaction item linked to Room DB. |
| **3. Budget Planner** | <img src="screenshots/3_budget_screen.png" width="220" /> | **Spending Limit Manager**<br>• Highlights monthly spending limit, total spent, and remaining funds.<br>• Interactive input form to set or update budget limit persisted in Room DB. |
| **4. Category Reports** | <img src="screenshots/4_reports_screen.png" width="220" /> | **Spending Breakdown & Analytics**<br>• Groups all expense transactions by category (*Food & Dining, Utilities, Transport, etc.*).<br>• Calculates relative spending percentage with progress bar indicators. |
| **5. Add Transaction** | <img src="screenshots/5_add_transaction_dialog.png" width="220" /> | **Entry Modal Dialog**<br>• Floating Action Button (+)-triggered modal dialog.<br>• Toggle between Income/Expense type, title, amount (₹), dynamic category dropdown, and optional notes. |

---

## ✨ Key Features

- 📊 **Real-time Balance & Budget Dashboard (`Home`)**: Instant overview of total balance, income vs expenses, interactive monthly budget progress bar, and recent transactions.
- 📜 **Complete Transaction History (`Activity`)**: Chronological transaction history log with dynamic filter chips (*All, Expense, Income*) and item deletion capability.
- 🎯 **Budget Planner (`Budget`)**: Set, update, and persist monthly spending limits with live spent vs. remaining amount indicators.
- 📈 **Category Analytics (`Reports`)**: Grouped spending totals by category with relative percentage progress indicators.
- ➕ **Transaction Entry Modal**: Modal dialog to seamlessly add income or expense transactions with title, amount (in ₹), category assignment, notes, and timestamping.
- 🔒 **Offline-First & Thread-Safe Persistence**: Built on Room DB with `Long` integer precision for monetary values to prevent floating-point calculation errors.

---

## 🏗 Architecture & Design

The project strictly follows **Clean Architecture** principles and **MVVM (Model-View-ViewModel)** pattern:

```
app/
 ├── data/
 │    ├── AppDatabase.kt           # Room Database definition
 │    ├── TransactionDao.kt        # Room DAO interface
 │    ├── TransactionEntity.kt     # Transaction Entity schema
 │    ├── BudgetEntity.kt          # Budget Entity schema
 │    └── TransactionRepository.kt # Repository Abstraction & Impl
 ├── ui/
 │    ├── PocketTrackViewModel.kt  # ViewModel observing Flows & exposing UiState
 │    ├── screens/
 │    │    ├── HomeScreen.kt       # Home Dashboard Composable
 │    │    ├── ActivityScreen.kt   # Full Transaction History Composable
 │    │    ├── BudgetScreen.kt     # Budget Manager Composable
 │    │    └── ReportsScreen.kt    # Category Reports Composable
 │    ├── dialogs/
 │    │    └── AddTransactionDialog.kt # Transaction Input Dialog
 │    └── theme/                   # Material 3 Color Palette & Typography
 └── MainActivity.kt               # Main Entry Activity & Navigation Scaffold
```

### Tech Stack & Libraries
- **Language**: Kotlin 2.2
- **UI Framework**: Jetpack Compose, Material Design 3 (M3)
- **Architecture**: MVVM + Repository Pattern
- **State Management**: `StateFlow`, `UiState`, `viewModelScope`, Flow `combine`
- **Database & Persistence**: Room Database 2.8.5, KSP (Kotlin Symbol Processing)
- **Concurrency**: Kotlin Coroutines, Asynchronous `Flow`

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug / Koala or newer
- JDK 11+
- Android SDK 35+

### Building & Running
1. Clone the repository:
   ```bash
   git clone https://github.com/salonicore/PocketTrack.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync dependencies.
4. Run on an Android Emulator or Physical Device (`compileSdk = 35`, `minSdk = 24`).

---

## 👨‍💻 Author

**Saloni**  
- GitHub: [@salonicore](https://github.com/salonicore)
- Project: PocketTrack (Android Native App)
