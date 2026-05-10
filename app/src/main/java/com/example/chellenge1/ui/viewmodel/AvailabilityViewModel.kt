package com.example.chellenge1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chellenge1.data.model.Availability
import com.example.chellenge1.data.repository.AppRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AvailabilityViewModel(private val repository: AppRepository) : ViewModel() {
    val availability: StateFlow<List<Availability>> = repository.allAvailability
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateAvailability(availability: Availability) {
        viewModelScope.launch {
            if (availability.id == 0) {
                repository.insertAvailability(availability)
            } else {
                repository.updateAvailability(availability)
            }
        }
    }

    init {
        // Initialize with default availability if empty
        viewModelScope.launch {
            repository.allAvailability.collect { list ->
                if (list.isEmpty()) {
                    for (day in 1..7) {
                        repository.insertAvailability(
                            Availability(dayOfWeek = day, startTime = "09:00", endTime = "17:00", isAvailable = true)
                        )
                    }
                }
            }
        }
    }
}
