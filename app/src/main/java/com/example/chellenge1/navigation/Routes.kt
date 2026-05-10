package com.example.chellenge1.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object Calendar : Route

    @Serializable
    data object Schedule : Route

    @Serializable
    data object Availability : Route
}
