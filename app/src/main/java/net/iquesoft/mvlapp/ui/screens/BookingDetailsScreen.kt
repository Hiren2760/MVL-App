package net.iquesoft.mvlapp.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iquesoft.mvlapp.ui.viewmodel.MainViewModel

@Composable
fun BookingDetailsScreen(
    viewModel: MainViewModel,
    onNavigateToHistory: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val booking by viewModel.bookingResult.collectAsState()

    BackHandler {
        viewModel.resetBooking()
        onNavigateBack()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        booking?.let { result ->
            Spacer(modifier = Modifier.height(24.dp))
            LocationInfoItem(label = "A", name = result.a.name, aqi = result.a.aqi, nickname = result.a.nickname)
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(24.dp))
            LocationInfoItem(label = "B", name = result.b.name, aqi = result.b.aqi, nickname = result.b.nickname)
            
            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Price", fontSize = 18.sp,fontWeight = FontWeight.Bold)
                Text(text = "${result.price.toInt()}", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.confirmBooking()
                onNavigateToHistory()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(text = "Book", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}

@Composable
fun LocationInfoItem(label: String, name: String, aqi: Int?, nickname: String?) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "$label ", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = name, fontSize = 18.sp,fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(modifier = Modifier.padding(start = 24.dp)) {
            Column {
                Text(text = "aqi", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "nickname", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.width(50.dp))
            Column {
                Text(text = "${aqi ?: 0}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = nickname ?: "-", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
