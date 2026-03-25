package com.fuad.walletnotescompose2.ui.screen.edit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.viewmodel.DashboardViewModel

@Composable
fun EditExpenseScreen(
    navController: NavController,
    id: String,
    title: String,
    amount: String,
    sources: String,
    viewModel: DashboardViewModel = viewModel()
) {

    var newTitle by remember { mutableStateOf(title) }
    var newAmount by remember { mutableStateOf(amount) }
    var newSource by remember { mutableStateOf(sources) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Edit Expense", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = newTitle,
            onValueChange = { newTitle = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = newAmount,
            onValueChange = { newAmount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = newSource,
            onValueChange = { newSource = it },
            label = { Text("Source") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 🔥 UPDATE
        Button(
            onClick = {
                viewModel.updateNote(
                    id,
                    newTitle,
                    newAmount,
                    newSource
                ) {
                    navController.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("UPDATE")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 🔥 DELETE
        Button(
            onClick = {
                viewModel.deleteNote(id) {
                    navController.popBackStack()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("DELETE")
        }
    }
}
