package com.example.assignment_2.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AlbumDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(album: Album): Long

    @Update
    suspend fun update(album: Album)

    @Delete
    suspend fun delete(album: Album)

    @Query("SELECT * FROM albums ORDER BY album_name ASC")
    fun getAllAlbums(): Flow<List<Album>>

    @Query("SELECT * FROM albums WHERE album_id = :albumId")
    suspend fun getAlbumById(albumId: Long): Album?

    @Transaction
    @Query("SELECT * FROM albums WHERE album_id = :albumId")
    fun getAlbumWithSongs(albumId: Long): Flow<AlbumWithSongs?>

    @Query(
        "SELECT * FROM albums " +
                "WHERE album_name LIKE '%' || :query || '%' " +
                "OR artist LIKE '%' || :query || '%' " +
                "ORDER BY album_name ASC"
    )
    fun searchAlbums(query: String): Flow<List<Album>>

    @Query("SELECT COUNT(*) FROM albums")
    fun getAlbumCount(): Flow<Int>
}