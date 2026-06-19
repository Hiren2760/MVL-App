package net.iquesoft.mvlapp.data.remote

import com.google.gson.annotations.SerializedName

data class GeoResponse(
    @SerializedName("localityInfo") val localityInfo: LocalityInfo?
)

data class LocalityInfo(
    @SerializedName("administrative") val administrative: List<Administrative>?
)

data class Administrative(
    @SerializedName("order") val order: Int,
    @SerializedName("name") val name: String
)
