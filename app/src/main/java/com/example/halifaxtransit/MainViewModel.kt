package com.example.halifaxtransit

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.halifaxtransit.data.Route
import com.example.halifaxtransit.data.TransitDatabase
import com.example.halifaxtransit.data.RouteRepository
import com.google.transit.realtime.GtfsRealtime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class MainViewModel(application: Application) : AndroidViewModel(application) {

    // GTFS realtime feed
    private val _gtfs = MutableStateFlow<GtfsRealtime.FeedMessage?>(null)
    val gtfs = _gtfs.asStateFlow()

    // Database + repository
    private val db = TransitDatabase.getDatabase(application)
    private val routeDao = db.routeDao()
    private val repository = RouteRepository(application, routeDao)

    // UI routes state
    val allRoutes = MutableStateFlow<List<Route>>(emptyList())

    init {
        viewModelScope.launch {
            repository.seedRoutesIfEmpty()
            loadRoutes()
        }
    }

    fun loadRoutes() = viewModelScope.launch(Dispatchers.IO) {
        allRoutes.value = repository.getAllRoutes()
    }

    fun toggleRoute(route: Route) = viewModelScope.launch(Dispatchers.IO) {
        val updated = route.copy(isSelected = !route.isSelected)
        routeDao.updateRoute(updated)
        loadRoutes()
    }

    suspend fun getSelectedRouteIds(): List<String> {
        return routeDao.getSelectedRoutes().map { it.routeId }
    }

    fun loadGtfsBusPositions() {
        viewModelScope.launch {
            try {
                val url = URL("https://gtfs.halifax.ca/realtime/Vehicle/VehiclePositions.pb")
                val feed = withContext(Dispatchers.IO) {
                    GtfsRealtime.FeedMessage.parseFrom(url.openStream())
                }
                _gtfs.value = feed
            } catch (e: Exception) {
                Log.e("GTFS", "Error loading GTFS: $e")
            }
        }
    }
}
