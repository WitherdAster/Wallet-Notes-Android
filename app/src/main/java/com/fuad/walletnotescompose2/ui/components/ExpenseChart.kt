package com.fuad.walletnotescompose2.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import me.bytebeats.views.charts.bar.BarChart
import me.bytebeats.views.charts.bar.BarChartData
import me.bytebeats.views.charts.bar.render.bar.SimpleBarDrawer
import me.bytebeats.views.charts.bar.render.label.SimpleLabelDrawer
import me.bytebeats.views.charts.bar.render.xaxis.SimpleXAxisDrawer
import me.bytebeats.views.charts.bar.render.yaxis.SimpleYAxisDrawer

@Composable
fun ExpenseChart(data: List<Float>) {

    val safeData = data.ifEmpty {
        listOf(0f, 0f, 0f, 0f, 0f, 0f, 0f)
    }

    val bars = safeData.mapIndexed { index, value ->
        BarChartData.Bar(
            value = value,
            label = "Transaksi ${index + 1}",
            color = Color(0xFF6C63FF)
        )
    }

    val chartData = BarChartData(
        bars = bars
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .padding(16.dp)
    ) {

        Text(
            text = "Pengeluaran 7 Transaksi Terakhir",
            style = MaterialTheme.typography.titleMedium,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        BarChart(
            barChartData = chartData,
            modifier = Modifier.fillMaxSize(),
            barDrawer = SimpleBarDrawer(),
            xAxisDrawer = SimpleXAxisDrawer(),
            yAxisDrawer = SimpleYAxisDrawer(),
            labelDrawer = SimpleLabelDrawer()
        )
    }
}
