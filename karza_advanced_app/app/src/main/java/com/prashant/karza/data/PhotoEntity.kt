package com.prashant.karza.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "photos")
data class PhotoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val path: String,
    val note: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
