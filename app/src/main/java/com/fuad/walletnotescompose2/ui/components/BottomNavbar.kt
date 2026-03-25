package com.fuad.walletnotescompose2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.navigation.Screen

@Composable
fun BottomNavBar(navController: NavController) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF6C63FF), Color(0xFF9C27B0))
                )
            ),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Home",
            tint = Color.White,
            modifier = Modifier.clickable {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.Dashboard.route)
                    launchSingleTop = true
                }
            }
        )

        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add",
            tint = Color.White,
            modifier = Modifier.clickable {
                navController.navigate(Screen.Add.route) {
                    launchSingleTop = true
                }
            }
        )

        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Profile",
            tint = Color.White,
            modifier = Modifier.clickable {
                navController.navigate(Screen.Profile.route) {
                    launchSingleTop = true
                }
            }
        )
    }
}
