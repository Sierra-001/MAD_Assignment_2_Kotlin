package com.example.assignment_2

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.assignment_2.data.AlbumRepository
import com.example.assignment_2.data.AlbumWithSongs
import com.example.assignment_2.data.Song
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AlbumDetailViewModel(
    private val repository: AlbumRepository,
    private val albumId: Long
) : ViewModel() {

    val albumWithSongs: StateFlow<AlbumWithSongs?> = repository
        .albumWithSongs(albumId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun addSong(title: String, duration: String, artist: String) {
        if (title.isBlank() || duration.isBlank() || artist.isBlank()) return
        viewModelScope.launch {
            repository.insertSong(
                Song(
                    albumId = albumId,
                    title = title.trim(),
                    duration = duration.trim(),
                    artist = artist.trim()
                )
            )
        }
    }

    fun updateSong(song: Song) {
        viewModelScope.launch { repository.updateSong(song) }
    }

    fun deleteSong(song: Song) {
        viewModelScope.launch { repository.deleteSong(song) }
    }

    companion object {
        fun factory(context: Context, albumId: Long): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val app = context.applicationContext as AlbumApplication
                    AlbumDetailViewModel(app.repository, albumId)
                }
            }
    }
}