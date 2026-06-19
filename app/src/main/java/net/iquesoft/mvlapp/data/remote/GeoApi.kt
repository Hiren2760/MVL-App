package net.iquesoft.mvlapp.data.remote

import net.iquesoft.mvlapp.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Query

interface GeoApi {
    @GET("data/reverse-geocode")
    suspend fun reverseGeocode(
        @Query("latitude") lat: Double,
        @Query("longitude") lng: Double,
        @Query("localityLanguage") lang: String = "en",
        @Query("key") key: String = BuildConfig.GEO_API_KEY
    ): GeoResponse
}
