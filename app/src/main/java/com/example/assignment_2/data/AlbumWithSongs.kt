package com.example.assignment_2.data

import androidx.room.Embedded
import androidx.room.Relation

data class AlbumWithSongs(
    @Embedded
    val album: Album,

    @Relation(
        parentColumn = "album_id",
        entityColumn = "album_id"
    )
    val songs: List<Song>
)