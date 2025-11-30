package com.example.halifaxtransit.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "routes")
data class Route(
    @PrimaryKey val routeId: Int,
    val routeName: String,
    val isSelected: Boolean = false
)
