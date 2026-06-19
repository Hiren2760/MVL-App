package net.iquesoft.mvlapp.data.remote

import com.google.gson.annotations.SerializedName

data class AqiResponse(
    @SerializedName("status") val status: String,
    @SerializedName("data") val data: AqiData?
)

data class AqiData(
    @SerializedName("aqi") val aqi: Int
)
