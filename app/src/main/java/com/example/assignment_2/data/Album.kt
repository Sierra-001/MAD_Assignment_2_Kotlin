package com.example.assignment_2.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
data class Album(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "album_id")
    val albumId: Long = 0,

    @ColumnInfo(name = "album_name")
    val name: String,

    @ColumnInfo(name = "artist")
    val artist: String
)