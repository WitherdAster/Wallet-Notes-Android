package com.fuad.walletnotescompose2.ui.screen.add

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.utils.SessionManager
import com.fuad.walletnotescompose2.viewmodel.DashboardViewModel

@Composable
fun AddExpenseScreen(
    navController: NavController,
    viewModel: DashboardViewModel = viewModel()
) {

    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var source by remember { mutableStateOf("Manual") }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val session = remember { SessionManager(context) }
    val token = session.getToken() ?: ""

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Tambah Expense", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = source,
            onValueChange = { source = it },
            label = { Text("Source") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (title.isEmpty() || amount.isEmpty()) {
                    Toast.makeText(context, "Title dan Amount harus diisi", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                if (token.isEmpty()) {
                    Toast.makeText(context, "Sesi berakhir, silakan login kembali", Toast.LENGTH_SHORT).show()
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                    return@Button
                }

                isLoading = true
                viewModel.addExpense(
                    token = token,
                    title = title,
                    amount = amount,
                    sources = source
                ) {
                    isLoading = false
                    Toast.makeText(context, "Berhasil menambah pengeluaran", Toast.LENGTH_SHORT).show()
                    navController.popBackStack() 
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLoading) "MENYIMPAN..." else "SIMPAN")
        }
    }
}
