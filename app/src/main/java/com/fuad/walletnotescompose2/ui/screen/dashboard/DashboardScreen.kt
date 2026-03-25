package com.fuad.walletnotescompose2.ui.screen.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.ui.components.ExpenseChart
import com.fuad.walletnotescompose2.utils.SessionManager
import com.fuad.walletnotescompose2.viewmodel.DashboardViewModel

@Composable
fun ExpenseItem(title: String, amount: String, time: String, onEditClick: () -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF6C63FF), Color(0xFF9C27B0))
                )
            )
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column {
            Text(title, color = Color.White)
            Text(text = formatRupiah(parseAmount(amount)), color = Color.White, fontWeight = FontWeight.Bold)
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(time, color = Color.White)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "EDIT",
                color = Color.White,
                modifier = Modifier.clickable { onEditClick() }
            )
        }
    }
}

@Composable
fun HeaderSection(total: Int, selectedFilter: String, onFilterChange: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF6C63FF),
                        Color(0xFF9C27B0)
                    )
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 🔹 TITLE
        Text(
            text = "TOTAL EXPENSE",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        // 🔹 FILTER (1D / 1W / 1M)
        Row {
            listOf("1D", "1W", "1M").forEach { filter ->
                Text(
                    text = filter,
                    color = if (filter == selectedFilter)
                        Color.White
                    else
                        Color.LightGray,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .clickable {
                            onFilterChange(filter)
                        }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔥 TOTAL EXPENSE
        Text(
            text = formatRupiah(total),
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

fun formatRupiah(amount: Int): String {
    return "Rp %,d".format(amount)
}

fun parseAmount(amount: String): Int {
    return amount
        .replace(".", "")
        .replace(",", "")
        .replace("Rp", "")
        .trim()
        .toIntOrNull() ?: 0
}

@Composable
fun DashboardScreen(navController: NavController, viewModel: DashboardViewModel = viewModel()) {

    val notes = viewModel.notes
    val selectedFilter = viewModel.selectedFilter
    val total = viewModel.getTotal()
    val chartData = viewModel.getChartData()

    val context = LocalContext.current
    val session = remember { SessionManager(context) }


    val userId = session.getUserId() ?: "1"

    LaunchedEffect(selectedFilter) {
        viewModel.loadNotes(userId) // ganti sesuai user login
    }

    Scaffold() { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF2F2F2)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                HeaderSection(
                    selectedFilter = selectedFilter,
                    total = total
                ) {
                    viewModel.selectedFilter = it
                }
            }

            // 📊 CHART SECTION
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    ExpenseChart(data = chartData)
                }
            }

            item {
                Text(
                    "Recent Expenses",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            items(notes) { note ->
                ExpenseItem(
                    title = note.title,
                    amount = note.amount,
                    time = note.created_at,
                    onEditClick = { navController.navigate(
                        "edit/${note.id_notes}/${note.title}/${note.amount}/${note.sources}"
                    )}
                )
            }
        }
    }
}
