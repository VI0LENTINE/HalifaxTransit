package com.example.halifaxtransit.data

import androidx.room.ColumnInfo
import com.squareup.moshi.Json
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "routes")
data class Route(
    @PrimaryKey
    @ColumnInfo(name = "route_id")
    @Json(name = "route_id")
    val routeId: String,

    @ColumnInfo(name = "route_name")
    @Json(name = "route_name")
    val routeName: String,

    @ColumnInfo(name = "is_selected")
    @Json(name = "is_selected")
    val isSelected: Boolean = false
)
