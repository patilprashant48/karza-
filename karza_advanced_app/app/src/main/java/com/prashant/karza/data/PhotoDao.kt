package com.prashant.karza.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PhotoDao {
    @Insert
    suspend fun insert(photo: PhotoEntity): Long

    @Query("SELECT * FROM photos ORDER BY createdAt DESC")
    suspend fun getAll(): List<PhotoEntity>
}
