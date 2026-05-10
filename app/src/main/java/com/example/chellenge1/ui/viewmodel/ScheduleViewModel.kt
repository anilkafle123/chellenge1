package com.example.chellenge1.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chellenge1.data.model.Appointment
import com.example.chellenge1.data.model.Availability
import com.example.chellenge1.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

class ScheduleViewModel(private val repository: AppRepository) : ViewModel() {
    val availability: StateFlow<List<Availability>> = repository.allAvailability
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedDate = MutableStateFlow(System.currentTimeMillis())
    val selectedDate: StateFlow<Long> = _selectedDate.asStateFlow()

    fun onDateSelected(date: Long) {
        _selectedDate.value = date
    }

    fun bookAppointment(
        title: String,
        description: String,
        startTime: Long,
        endTime: Long,
        attendeeName: String,
        attendeeEmail: String
    ) {
        viewModelScope.launch {
            repository.insertAppointment(
                Appointment(
                    title = title,
                    description = description,
                    startTime = startTime,
                    endTime = endTime,
                    attendeeName = attendeeName,
                    attendeeEmail = attendeeEmail
                )
            )
        }
    }
}
