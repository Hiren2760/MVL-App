package net.iquesoft.mvlapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import net.iquesoft.mvlapp.ui.navigation.Screen
import net.iquesoft.mvlapp.ui.screens.*
import net.iquesoft.mvlapp.ui.viewmodel.MainViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MvlAppNavigation()
                }
            }
        }
    }
}

@Composable
fun MvlAppNavigation() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Map.route
    ) {
        composable(Screen.Map.route) {
            MapScreen(
                viewModel = viewModel,
                onNavigateToEdit = { type ->
                    navController.navigate(Screen.EditNickname.createRoute(type))
                },
                onNavigateToBooking = {
                    navController.navigate(Screen.BookingDetails.route)
                }
            )
        }
        composable(Screen.EditNickname.route) { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: "A"
            EditLocationScreen(
                type = type,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.BookingDetails.route) {
            BookingDetailsScreen(
                viewModel = viewModel,
                onNavigateToHistory = {
                    navController.navigate(Screen.History.route) {
                        popUpTo(Screen.Map.route)
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.History.route) {
            HistoryScreen(viewModel = viewModel)
        }
    }
}
