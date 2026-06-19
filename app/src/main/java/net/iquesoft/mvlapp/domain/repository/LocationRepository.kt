package net.iquesoft.mvlapp.domain.repository

import net.iquesoft.mvlapp.domain.model.LocationInfo

interface LocationRepository {
    suspend fun getAddress(lat: Double, lng: Double): String
    suspend fun getAqi(lat: Double, lng: Double): Int
    fun getCachedLocations(): List<LocationInfo>
    fun addToCache(location: LocationInfo)
}
