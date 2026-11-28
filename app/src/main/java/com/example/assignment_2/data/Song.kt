package com.example.assignment_2.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "songs",
    foreignKeys = [
        ForeignKey(
            entity = Album::class,
            parentColumns = ["album_id"],
            childColumns = ["album_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("album_id")]
)
data class Song(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "song_id")
    val songId: Long = 0,

    @ColumnInfo(name = "album_id")
    val albumId: Long,

    @ColumnInfo(name = "song_name")
    val title: String,

    @ColumnInfo(name = "duration")
    val duration: String,

    @ColumnInfo(name = "artist")
    val artist: String
)