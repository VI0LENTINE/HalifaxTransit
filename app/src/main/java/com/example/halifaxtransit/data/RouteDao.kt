package com.example.halifaxtransit.data

import androidx.room.*

@Dao
interface RouteDao {

    @Query("SELECT COUNT(*) FROM routes")
    suspend fun countRoutes(): Int

    @Query("SELECT * FROM routes ORDER BY route_id ASC")
    suspend fun getAllRoutes(): List<Route>

    @Query("SELECT * FROM routes WHERE is_selected = 1")
    suspend fun getSelectedRoutes(): List<Route>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutes(routes: List<Route>)

    @Update
    suspend fun updateRoute(route: Route)

}
