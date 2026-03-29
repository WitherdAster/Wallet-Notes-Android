package com.fuad.walletnotescompose2.ui.screen.edit

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.utils.SessionManager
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
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val session = remember { SessionManager(context) }
    val token = session.getToken() ?: ""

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
            modifier = Modifier.fillMaxWidth(),
            enabled = false // Backend logic doesn't update source in the query you provided
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 🔥 UPDATE
        Button(
            onClick = {
                if (newTitle.isEmpty() || newAmount.isEmpty()) {
                    Toast.makeText(context, "Title dan Amount harus diisi", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                isLoading = true
                viewModel.updateExpense(
                    token = token,
                    id = id,
                    title = newTitle,
                    amount = newAmount
                ) {
                    isLoading = false
                    Toast.makeText(context, "Berhasil update pengeluaran", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "UPDATING..." else "UPDATE")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 🔥 DELETE
        Button(
            onClick = {
                if (token.isEmpty()) {
                    Toast.makeText(context, "Sesi berakhir", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                
                isLoading = true
                viewModel.deleteExpense(token, id) {
                    isLoading = false
                    Toast.makeText(context, "Berhasil menghapus pengeluaran", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                }
            },
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "DELETING..." else "DELETE")
        }
    }
}
