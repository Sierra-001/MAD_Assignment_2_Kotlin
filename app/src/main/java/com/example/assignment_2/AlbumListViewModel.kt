package com.example.assignment_2

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.assignment_2.data.Album
import com.example.assignment_2.data.AlbumRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AlbumListViewModel(
    private val repository: AlbumRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val albums: StateFlow<List<Album>> = _searchQuery
        .debounce(300)  // wait 300ms after typing stops before querying
        .flatMapLatest { query ->
            if (query.isBlank()) repository.allAlbums
            else repository.searchAlbums(query)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val albumCount: StateFlow<Int> = repository.albumCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun addAlbum(name: String, artist: String, onDone: (Long) -> Unit = {}) {
        if (name.isBlank() || artist.isBlank()) return
        viewModelScope.launch {
            val id = repository.insertAlbum(
                Album(name = name.trim(), artist = artist.trim())
            )
            onDone(id)
        }
    }

    fun deleteAlbum(album: Album) {
        viewModelScope.launch { repository.deleteAlbum(album) }
    }

    fun updateAlbum(album: Album) {
        viewModelScope.launch { repository.updateAlbum(album) }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = context.applicationContext as AlbumApplication
                AlbumListViewModel(app.repository)
            }
        }
    }
}