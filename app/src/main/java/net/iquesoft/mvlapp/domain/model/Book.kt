package net.iquesoft.mvlapp.domain.model

data class Book(
    val a: LocationInfo,
    val b: LocationInfo,
    val price: Double,
    val id: String? = null
)
