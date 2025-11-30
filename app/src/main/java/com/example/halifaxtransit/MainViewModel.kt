package com.example.halifaxtransit

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.halifaxtransit.data.Route
import com.example.halifaxtransit.data.TransitDatabase
import com.google.transit.realtime.GtfsRealtime
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val _gtfs = MutableStateFlow<GtfsRealtime.FeedMessage?>(null)
    val gtfs = _gtfs.asStateFlow()

    private val db = TransitDatabase.getDatabase(application)
    private val dao = db.routeDao()

    val allRoutes = MutableStateFlow<List<Route>>(emptyList())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            seedDatabase()
            loadRoutes()
        }
    }

    private fun seedDatabase() = viewModelScope.launch(Dispatchers.IO) {
        val existing = dao.getAllRoutes()

        if (existing.isEmpty()) {
            val halifaxRoutes = listOf(
                Route(1, "1 Spring Garden"),
                Route(2, "2 Fairview"),
                Route(3, "3 Crosstown"),
                Route(4, "4 Rosedale")
            )

            dao.insertRoutes(halifaxRoutes)
        }
    }

    fun loadRoutes() = viewModelScope.launch(Dispatchers.IO) {
        allRoutes.value = dao.getAllRoutes()
    }

    fun toggleRoute(route: Route) = viewModelScope.launch(Dispatchers.IO) {
        val updated = route.copy(isSelected = !route.isSelected)
        dao.updateRoute(updated)
        loadRoutes()
    }

    suspend fun getSelectedRouteIds(): List<Int> {
        return dao.getSelectedRoutes().map { it.routeId }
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
