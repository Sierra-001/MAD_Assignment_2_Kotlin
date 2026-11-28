package com.example.assignment_2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SongDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(song: Song): Long

    @Update
    suspend fun update(song: Song)

    @Delete
    suspend fun delete(song: Song)

    @Query("DELETE FROM songs WHERE song_id = :songId")
    suspend fun deleteById(songId: Long)

    @Query("SELECT * FROM songs WHERE album_id = :albumId ORDER BY song_id ASC")
    fun getSongsForAlbum(albumId: Long): Flow<List<Song>>

    @Query("SELECT * FROM songs WHERE song_id = :songId")
    suspend fun getSongById(songId: Long): Song?

    @Query("SELECT COUNT(*) FROM songs WHERE album_id = :albumId")
    fun getSongCountForAlbum(albumId: Long): Flow<Int>
}