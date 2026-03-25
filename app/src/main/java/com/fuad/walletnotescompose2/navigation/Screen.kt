package com.fuad.walletnotescompose2.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Add : Screen("add")
    object Profile : Screen("profile")

    object Edit : Screen("edit/{id}/{title}/{amount}/{sources}")

    object Login : Screen("login")

    object Register : Screen("register")

}