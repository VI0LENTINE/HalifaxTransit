package com.example.halifaxtransit.data

import androidx.room.*

@Dao
interface RouteDao {

    @Query("SELECT * FROM routes ORDER BY routeId ASC")
    suspend fun getAllRoutes(): List<Route>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutes(routes: List<Route>)

    @Update
    suspend fun updateRoute(route: Route)

    @Query("SELECT * FROM routes WHERE isSelected = 1")
    suspend fun getSelectedRoutes(): List<Route>
}
