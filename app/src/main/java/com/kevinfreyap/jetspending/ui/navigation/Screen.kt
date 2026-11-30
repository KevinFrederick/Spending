package com.kevinfreyap.jetspending.ui.navigation

sealed class Screen(val route: String) {
    data object OnBoarding: Screen("onboarding")
    data object SignUp: Screen("sign_up") {
        const val ROUTE_WITH_ARGS = "sign_up?showGuestButton={showGuestButton}"
        fun createRoute(showGuestButton: Boolean = true): String {
            return "sign_up?showGuestButton=$showGuestButton"
        }
    }
    data object SignIn: Screen("sign_in")
    data object Dashboard: Screen("dashboard")
    data object Report: Screen("report") {
        const val ROUTE_WITH_ARGS = "report?fromWeeklyNotification={fromWeeklyNotification}"
        fun createRoute(fromWeeklyNotification: Boolean = false): String {
            return "report?fromWeeklyNotification=$fromWeeklyNotification"
        }
    }
    data object Settings: Screen("settings")
    data object TransactionForm: Screen("transaction_form") {
        const val ROUTE_WITH_ARGS = "transaction_form?transactionId={transactionId}"
        fun createRoute(transactionId: String? = null): String {
            return if (transactionId != null) {
                "transaction_form?transactionId=$transactionId"
            } else {
                "transaction_form"
            }
        }
    }
    data object TransactionList: Screen("transactions")
    data object TransactionDetail: Screen("detail/{transactionId}") {
        fun createRoute(transactionId: String) = "detail/$transactionId"
    }
    data object EditProfile: Screen("edit_profile")
    data object Notification: Screen("notification")
    data object PrivacySecurity: Screen("privacy_security")
}
