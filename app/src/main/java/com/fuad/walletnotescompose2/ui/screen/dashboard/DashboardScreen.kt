package com.fuad.walletnotescompose2.ui.screen.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.fuad.walletnotescompose2.ui.components.ExpenseChart
import com.fuad.walletnotescompose2.utils.SessionManager
import com.fuad.walletnotescompose2.viewmodel.DashboardViewModel

@Composable
fun HeaderSection(total: Int, selectedFilter: String, onFilterChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF6C63FF), Color(0xFF9C27B0))
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "TOTAL EXPENSE", color = Color.White, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        Row {
            listOf("1D", "1W", "1M").forEach { filter ->
                Text(
                    text = filter,
                    color = if (filter == selectedFilter) Color.White else Color.LightGray,
                    modifier = Modifier.padding(horizontal = 8.dp).clickable { onFilterChange(filter) }
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = formatRupiah(total), color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ExpenseItem(title: String, amount: Int, time: String, onEditClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onEditClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(text = time, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = formatRupiah(amount), style = MaterialTheme.typography.titleMedium, color = Color(0xFFE91E63), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(imageVector = Icons.Default.Edit, contentDescription = "Edit", tint = Color.Gray, modifier = Modifier.size(20.dp))
            }
        }
    }
}

fun formatRupiah(amount: Int): String {
    return "Rp %,d".format(amount)
}

@Composable
fun DashboardScreen(navController: NavController, viewModel: DashboardViewModel = viewModel()) {
    val notes = viewModel.notes
    val selectedFilter = viewModel.selectedFilter
    val total = viewModel.getTotalByFilter()
    val chartData = viewModel.getChartData()
    val isLoading = viewModel.isLoading

    val context = LocalContext.current
    val session = remember { SessionManager(context) }
    val token = session.getToken() ?: ""

    // 🔥 Refresh data whenever the screen is resumed (e.g., coming back from Edit/Add)
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (token.isNotEmpty()) {
                    viewModel.loadNotes(token)
                    viewModel.loadSummary(token)
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Also fetch when filter changes
    LaunchedEffect(selectedFilter) {
        if (token.isNotEmpty()) {
            viewModel.loadNotes(token)
            viewModel.loadSummary(token)
        }
    }

    Scaffold { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (isLoading && notes.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().background(Color(0xFFF2F2F2)),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        HeaderSection(selectedFilter = selectedFilter, total = total) {
                            viewModel.selectedFilter = it
                        }
                    }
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
                        Text("Recent Expenses", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
                    }
                    if (notes.isEmpty() && !isLoading) {
                        item {
                            Text("No expenses found", modifier = Modifier.fillMaxWidth().padding(top = 20.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center, color = Color.Gray)
                        }
                    } else {
                        items(notes) { note ->
                            ExpenseItem(
                                title = note.title,
                                amount = note.amount,
                                time = note.created_at,
                                onEditClick = {
                                    navController.navigate("edit/${note.id_notes}/${note.title}/${note.amount}/${note.sources}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
