package net.iquesoft.mvlapp.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import net.iquesoft.mvlapp.ui.viewmodel.MainViewModel

@SuppressLint("MissingPermission")
@Composable
fun MapScreen(
    viewModel: MainViewModel,
    onNavigateToEdit: (String) -> Unit,
    onNavigateToBooking: () -> Unit
) {
    val locationA by viewModel.locationA.collectAsState()
    val locationB by viewModel.locationB.collectAsState()
    val currentAqi by viewModel.currentAqi.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(37.5665, 126.9780), 15f) // Seoul
    }

    val context = LocalContext.current
    var locationPermissionGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        locationPermissionGranted = permissions.values.any { it }
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    LaunchedEffect(cameraPositionState.isMoving) {
        if (!cameraPositionState.isMoving) {
            val center = cameraPositionState.position.target
            viewModel.updateAqi(center.latitude, center.longitude)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        // Top Bar: AQI
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "aqi:- ",
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "${currentAqi ?: "-"}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            }
        }

        // Middle: Map
        Box(modifier = Modifier.weight(1f)) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = false,
                    myLocationButtonEnabled = locationPermissionGranted
                ),
                properties = MapProperties(isMyLocationEnabled = locationPermissionGranted)
            )

            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Center Marker",
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(48.dp),
                tint = Color.Black
            )
            
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }

        // Bottom Bar: Locations and Action Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                LocationLabel(
                    label = "A",
                    name = locationA?.nickname ?: locationA?.name,
                    onClick = {
                        if (locationA != null) onNavigateToEdit("A")
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
                LocationLabel(
                    label = "B",
                    name = locationB?.nickname ?: locationB?.name,
                    onClick = {
                        if (locationB != null) onNavigateToEdit("B")
                    }
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    val center = cameraPositionState.position.target
                    when {
                        locationA == null -> viewModel.setLocationA(center.latitude, center.longitude)
                        locationB == null -> viewModel.setLocationB(center.latitude, center.longitude)
                        else -> {
                            viewModel.book()
                            onNavigateToBooking()
                        }
                    }
                },
                modifier = Modifier
                    .height(100.dp)
                    .width(85.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
            ) {
                Text(
                    text = if (locationA != null && locationB != null) "Book" else when {
                        locationA == null -> "Set A"
                        locationB == null -> "Set B"
                        else -> "Book"
                    },
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun LocationLabel(label: String, name: String?, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = name != null) { onClick() },
        color = Color(0xFFF5F5F5),
        shape = RoundedCornerShape(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "$label ", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = name ?: "", maxLines = 1, fontSize = 14.sp)
        }
    }
}
