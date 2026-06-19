package net.iquesoft.mvlapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.iquesoft.mvlapp.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditLocationScreen(
    type: String,
    viewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    val location = if (type == "A") viewModel.locationA.collectAsState().value else viewModel.locationB.collectAsState().value
    var nickname by remember { mutableStateOf(location?.nickname ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                        Text(text = "$type ${location?.name ?: ""}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(text = "aqi:-  ${location?.aqi ?: 0}",fontSize = 20.sp)
            
            Spacer(modifier = Modifier.weight(1f))

            OutlinedTextField(
                value = nickname,
                onValueChange = { if (it.length <= 20) nickname = it },
                label = { Text("nickname") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.updateNickname(type, nickname)
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(text = "Set", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }
    }
}
