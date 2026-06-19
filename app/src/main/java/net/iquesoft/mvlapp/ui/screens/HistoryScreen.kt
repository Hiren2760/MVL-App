package net.iquesoft.mvlapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iquesoft.mvlapp.ui.viewmodel.MainViewModel
import java.util.*

@Composable
fun HistoryScreen(
    viewModel: MainViewModel
) {
    val history by viewModel.history.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        val calendar = Calendar.getInstance()
        viewModel.fetchHistory(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH) + 1)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        // Summary Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            SummaryItem(label = "Total Count", value = "${history.size}")
            SummaryItem(label = "Total Price", value = "${history.sumOf { it.price }.toInt()}")
        }

        HorizontalDivider(thickness = 5.dp, color = Color.LightGray)

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(history) { book ->
                    HistoryItem(book)
                }
            }
        }
    }
}

@Composable
fun SummaryItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, color = Color.Gray, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 24.sp)
    }
}

@Composable
fun HistoryItem(book: net.iquesoft.mvlapp.domain.model.Book) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "A: ${book.a.name}", fontWeight = FontWeight.Bold)
                    if (!book.a.nickname.isNullOrEmpty()) {
                        Text(text = "(${book.a.nickname})", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text(text = "aqi: ${book.a.aqi ?: 0}", fontSize = 12.sp, color = Color.Gray)
                }
                Text(text = "${book.price.toInt()}", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(8.dp))

            Column {
                Text(text = "B: ${book.b.name}", fontWeight = FontWeight.Bold)
                if (!book.b.nickname.isNullOrEmpty()) {
                    Text(text = "(${book.b.nickname})", fontSize = 12.sp, color = Color.Gray)
                }
                Text(text = "aqi: ${book.b.aqi ?: 0}", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}
