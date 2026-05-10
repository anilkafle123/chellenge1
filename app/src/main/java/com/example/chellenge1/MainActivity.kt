package com.example.chellenge1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.chellenge1.navigation.Route
import com.example.chellenge1.ui.screens.AvailabilityScreen
import com.example.chellenge1.ui.screens.CalendarScreen
import com.example.chellenge1.ui.screens.ScheduleScreen
import com.example.chellenge1.ui.theme.Chellenge1Theme
import com.example.chellenge1.ui.viewmodel.AvailabilityViewModel
import com.example.chellenge1.ui.viewmodel.CalendarViewModel
import com.example.chellenge1.ui.viewmodel.ScheduleViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Chellenge1Theme {
                MainApp()
            }
        }
    }
}

class Factory(private val application: Chellenge1Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalendarViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalendarViewModel(application.repository) as T
        }
        if (modelClass.isAssignableFrom(ScheduleViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ScheduleViewModel(application.repository) as T
        }
        if (modelClass.isAssignableFrom(AvailabilityViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AvailabilityViewModel(application.repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

@Composable
fun MainApp() {
    val context = LocalContext.current
    val app = context.applicationContext as Chellenge1Application
    val factory = Factory(app)
    val backStack = rememberNavBackStack(Route.Calendar)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val currentRoute = backStack.lastOrNull()
                NavigationBarItem(
                    selected = currentRoute == Route.Calendar,
                    onClick = { 
                        if (currentRoute != Route.Calendar) {
                            backStack.clear()
                            backStack.add(Route.Calendar)
                        }
                    },
                    icon = { Icon(Icons.Rounded.CalendarMonth, contentDescription = "Calendar") },
                    label = { Text("Calendar") }
                )
                NavigationBarItem(
                    selected = currentRoute == Route.Schedule,
                    onClick = { 
                        if (currentRoute != Route.Schedule) {
                            backStack.clear()
                            backStack.add(Route.Schedule)
                        }
                    },
                    icon = { Icon(Icons.Rounded.Schedule, contentDescription = "Schedule") },
                    label = { Text("Schedule") }
                )
                NavigationBarItem(
                    selected = currentRoute == Route.Availability,
                    onClick = { 
                        if (currentRoute != Route.Availability) {
                            backStack.clear()
                            backStack.add(Route.Availability)
                        }
                    },
                    icon = { Icon(Icons.Rounded.Settings, contentDescription = "Availability") },
                    label = { Text("Availability") }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = { if (backStack.size > 1) backStack.removeAt(backStack.size - 1) },
            entryProvider = { route ->
                when (route) {
                    is Route.Calendar -> NavEntry(route) { 
                        val viewModel: CalendarViewModel = viewModel(factory = factory)
                        AdaptiveScreenWrapper { CalendarScreen(viewModel) }
                    }
                    is Route.Schedule -> NavEntry(route) { 
                        val viewModel: ScheduleViewModel = viewModel(factory = factory)
                        AdaptiveScreenWrapper { ScheduleScreen(viewModel) }
                    }
                    is Route.Availability -> NavEntry(route) { 
                        val viewModel: AvailabilityViewModel = viewModel(factory = factory)
                        AdaptiveScreenWrapper { AvailabilityScreen(viewModel) }
                    }
                    else -> error("Unknown route")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdaptiveScreenWrapper(content: @Composable () -> Unit) {
    val navigator = rememberListDetailPaneScaffoldNavigator<Nothing>()
    NavigableListDetailPaneScaffold(
        navigator = navigator,
        listPane = {
            AnimatedPane {
                content()
            }
        },
        detailPane = {
            // Placeholder for detail pane in multi-pane layouts
            AnimatedPane {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    // Could show selected item details here
                }
            }
        }
    )
}
