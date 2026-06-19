package net.iquesoft.mvlapp.domain.usecase

import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.repository.LocationRepository
import javax.inject.Inject

class GetLocationInfoUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(lat: Double, lng: Double): LocationInfo {
        val address = locationRepository.getAddress(lat, lng)
        val aqi = locationRepository.getAqi(lat, lng)
        return LocationInfo(
            latitude = lat,
            longitude = lng,
            name = address,
            aqi = aqi
        )
    }
}
