package com.example.assignment_2

import android.app.Application
import com.example.assignment_2.data.AlbumRepository
import com.example.assignment_2.data.AppDatabase

class AlbumApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getInstance(this)
    }

    val repository: AlbumRepository by lazy {
        AlbumRepository(database.albumDao(), database.songDao())
    }
}