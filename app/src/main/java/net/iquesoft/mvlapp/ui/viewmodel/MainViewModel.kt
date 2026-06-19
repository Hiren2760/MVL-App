package net.iquesoft.mvlapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iquesoft.mvlapp.domain.model.Book
import net.iquesoft.mvlapp.domain.model.LocationInfo
import net.iquesoft.mvlapp.domain.usecase.*
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getLocationInfoUseCase: GetLocationInfoUseCase,
    private val bookLocationUseCase: BookLocationUseCase,
    private val locationRepository: net.iquesoft.mvlapp.domain.repository.LocationRepository
) : ViewModel() {

    private val _locationA = MutableStateFlow<LocationInfo?>(null)
    val locationA = _locationA.asStateFlow()

    private val _locationB = MutableStateFlow<LocationInfo?>(null)
    val locationB = _locationB.asStateFlow()

    private val _currentAqi = MutableStateFlow<Int?>(null)
    val currentAqi = _currentAqi.asStateFlow()

    private val _bookingResult = MutableStateFlow<Book?>(null)
    val bookingResult = _bookingResult.asStateFlow()

    private val _history = MutableStateFlow<List<Book>>(emptyList())
    val history = _history.asStateFlow()

    private val localHistory = mutableListOf<Book>()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun updateAqi(lat: Double, lng: Double) {
        viewModelScope.launch {
            try {
                val info = getLocationInfoUseCase(lat, lng)
                _currentAqi.value = info.aqi
            } catch (e: Exception) {
                _currentAqi.value = null
            }
        }
    }

    fun setLocationA(lat: Double, lng: Double) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val info = getLocationInfoUseCase(lat, lng)
                _locationA.value = info
                locationRepository.addToCache(info)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setLocationB(lat: Double, lng: Double) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val info = getLocationInfoUseCase(lat, lng)
                _locationB.value = info
                locationRepository.addToCache(info)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateNickname(type: String, nickname: String) {
        if (type == "A") {
            _locationA.update { it?.copy(nickname = nickname) }
        } else {
            _locationB.update { it?.copy(nickname = nickname) }
        }
    }

    fun book() {
        val a = _locationA.value ?: return
        val b = _locationB.value ?: return
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val result = bookLocationUseCase(a, b)
                _bookingResult.value = result.copy(a = a, b = b)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun confirmBooking() {
        _bookingResult.value?.let { book ->
            localHistory.add(0, book)
            _history.value = localHistory.toList()
            resetBooking()
        }
    }

    fun fetchHistory(year: Int, month: Int) {
        _history.value = localHistory.toList()
    }

    fun resetBooking() {
        _locationA.value = null
        _locationB.value = null
        _bookingResult.value = null
    }
}
