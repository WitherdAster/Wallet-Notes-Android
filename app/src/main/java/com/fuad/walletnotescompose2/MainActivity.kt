package com.fuad.walletnotescompose2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*
import com.fuad.walletnotescompose2.navigation.Screen
import com.fuad.walletnotescompose2.ui.screen.dashboard.DashboardScreen
import com.fuad.walletnotescompose2.ui.screen.add.AddExpenseScreen
import com.fuad.walletnotescompose2.ui.screen.profile.ProfileScreen
import com.fuad.walletnotescompose2.ui.screen.edit.EditExpenseScreen
import com.fuad.walletnotescompose2.ui.components.BottomNavBar
import com.fuad.walletnotescompose2.ui.screen.LoginScreen
import com.fuad.walletnotescompose2.ui.screen.RegisterScreen
import com.fuad.walletnotescompose2.utils.SessionManager

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val context = LocalContext.current
            val session = SessionManager(context)
            
            // 🔥 Tentukan start destination berdasarkan status login
            val startDestination = if (session.isLoggedIn()) Screen.Dashboard.route else Screen.Login.route

            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            // Sembunyikan bottom bar untuk Login dan Register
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
                    startDestination = startDestination,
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
                        ProfileScreen(navController)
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
