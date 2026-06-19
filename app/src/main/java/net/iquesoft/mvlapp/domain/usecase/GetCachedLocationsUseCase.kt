package net.iquesoft.mvlapp.domain.usecase

import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.repository.LocationRepository
import javax.inject.Inject

class GetCachedLocationsUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {
    operator fun invoke(): List<LocationInfo> {
        return locationRepository.getCachedLocations()
    }
}
