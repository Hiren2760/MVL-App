package net.iquesoft.mvlapp.data.repository

import net.iquesoft.mvlapp.data.remote.AqiApi
import net.iquesoft.mvlapp.data.remote.GeoApi
import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.repository.LocationRepository
import javax.inject.Inject
import kotlin.math.roundToInt

class LocationRepositoryImpl @Inject constructor(
    private val geoApi: GeoApi,
    private val aqiApi: AqiApi
) : LocationRepository {

    private val cache = mutableListOf<LocationInfo>()

    override suspend fun getAddress(lat: Double, lng: Double): String {
        val cached = findInCache(lat, lng)
        if (cached != null) return cached.name

        val response = geoApi.reverseGeocode(lat, lng)
        val adminList = response.localityInfo?.administrative ?: return "Unknown Location"
        
        val top2 = adminList.sortedByDescending { it.order }.take(2)
        
        val name = if (top2.size >= 2) {
            "${top2[1].name}, ${top2[0].name}"
        } else if (top2.isNotEmpty()) {
            top2[0].name
        } else {
            "Unknown Location"
        }
        
        return name
    }

    override suspend fun getAqi(lat: Double, lng: Double): Int {
        val cached = findInCache(lat, lng)
        if (cached != null && cached.aqi != null) return cached.aqi

        val response = aqiApi.getAqi(lat, lng)
        return response.data?.aqi ?: 0
    }

    override fun getCachedLocations(): List<LocationInfo> = cache.toList()

    override fun addToCache(location: LocationInfo) {
        if (findInCache(location.latitude, location.longitude) == null) {
            cache.add(location)
        }
    }

    private fun findInCache(lat: Double, lng: Double): LocationInfo? {
        return cache.find { 
            (it.latitude * 1000).roundToInt() == (lat * 1000).roundToInt() &&
            (it.longitude * 1000).roundToInt() == (lng * 1000).roundToInt()
        }
    }
}
