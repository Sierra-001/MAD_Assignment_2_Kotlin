package com.example.assignment_2.data

import kotlinx.coroutines.flow.Flow

class AlbumRepository(
    private val albumDao: AlbumDao,
    private val songDao: SongDao
) {
    val allAlbums: Flow<List<Album>> = albumDao.getAllAlbums()
    fun searchAlbums(query: String): Flow<List<Album>> = albumDao.searchAlbums(query)
    fun albumCount(): Flow<Int> = albumDao.getAlbumCount()
    fun albumWithSongs(albumId: Long): Flow<AlbumWithSongs?> = albumDao.getAlbumWithSongs(albumId)

    suspend fun insertAlbum(album: Album): Long = albumDao.insert(album)
    suspend fun updateAlbum(album: Album) = albumDao.update(album)
    suspend fun deleteAlbum(album: Album) = albumDao.delete(album)

    fun songsForAlbum(albumId: Long): Flow<List<Song>> = songDao.getSongsForAlbum(albumId)
    fun songCountForAlbum(albumId: Long): Flow<Int> = songDao.getSongCountForAlbum(albumId)
    suspend fun getSong(songId: Long): Song? = songDao.getSongById(songId)

    suspend fun insertSong(song: Song): Long = songDao.insert(song)
    suspend fun updateSong(song: Song) = songDao.update(song)
    suspend fun deleteSong(song: Song) = songDao.delete(song)
}