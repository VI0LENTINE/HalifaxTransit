package com.example.halifaxtransit.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

class RouteRepository(
    private val context: Context,
    private val routeDao: RouteDao
) {

    suspend fun seedRoutesIfEmpty() = withContext(Dispatchers.IO) {
        val count = routeDao.countRoutes()
        if (count > 0) return@withContext

        val jsonString = context.assets.open("routes.json").bufferedReader().use { it.readText() }
        val json = JSONArray(jsonString)

        val routes = mutableListOf<Route>()

        for (i in 0 until json.length()) {
            val obj = json.getJSONObject(i)

            val id = obj.getString("route_id")
            val name = obj.optString("route_name", "Route $id")

            routes.add(Route(id, name))
        }

        routeDao.insertRoutes(routes)
    }

    suspend fun getAllRoutes() = routeDao.getAllRoutes()
}
