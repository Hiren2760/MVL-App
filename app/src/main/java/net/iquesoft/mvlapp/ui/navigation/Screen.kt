package net.iquesoft.mvlapp.ui.navigation

sealed class Screen(val route: String) {
    object Map : Screen("map")
    object EditNickname : Screen("edit/{type}") {
        fun createRoute(type: String) = "edit/$type"
    }
    object BookingDetails : Screen("booking_details")
    object History : Screen("history")

}
