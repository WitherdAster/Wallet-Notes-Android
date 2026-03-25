package com.fuad.walletnotescompose2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.fuad.walletnotescompose2.navigation.Screen
import com.fuad.walletnotescompose2.ui.screen.dashboard.DashboardScreen
import com.fuad.walletnotescompose2.ui.screen.add.AddExpenseScreen
import com.fuad.walletnotescompose2.ui.screen.profile.ProfileScreen
import com.fuad.walletnotescompose2.ui.screen.edit.EditExpenseScreen
import com.fuad.walletnotescompose2.ui.components.BottomNavBar
import com.fuad.walletnotescompose2.ui.screen.LoginScreen
import com.fuad.walletnotescompose2.ui.screen.RegisterScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            // Hide bottom bar for Login and Register screens
            val showBottomBar = currentRoute != Screen.Login.route && currentRoute != "register"

            Scaffold(
                bottomBar = {
                    if (showBottomBar) {
                        BottomNavBar(navController)
                    }
                }
            ) { padding ->

                NavHost(
                    navController = navController,
                    startDestination = Screen.Login.route, // Set Login as the start destination
                    modifier = Modifier.padding(padding)
                ) {

                    composable(Screen.Login.route) {
                        LoginScreen(navController)
                    }

                    composable("register") {
                        RegisterScreen(navController)
                    }

                    composable(Screen.Dashboard.route) {
                        DashboardScreen(navController)
                    }

                    composable(Screen.Add.route) {
                        AddExpenseScreen(navController)
                    }

                    composable(Screen.Profile.route) {
                        ProfileScreen()
                    }

                    composable(
                        "edit/{id}/{title}/{amount}/{sources}"
                    ) { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id") ?: ""
                        val title = backStackEntry.arguments?.getString("title") ?: ""
                        val amount = backStackEntry.arguments?.getString("amount") ?: ""
                        val sources = backStackEntry.arguments?.getString("sources") ?: ""

                        EditExpenseScreen(navController, id, title, amount, sources)
                    }
                }
            }
        }
    }
}
