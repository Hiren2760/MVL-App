package net.iquesoft.mvlapp.domain.model

data class LocationInfo(
    val latitude: Double,
    val longitude: Double,
    val name: String,
    val nickname: String? = null,
    val aqi: Int? = null
)
