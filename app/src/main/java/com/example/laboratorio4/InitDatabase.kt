package com.example.laboratorio4

import android.app.Application
import androidx.room.Room
import com.example.laboratorio4.database.AppDatabase

class InitDatabase : Application() {

    companion object {
        lateinit var database: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()

        database = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "AppDatabase"
        ).build()
    }
}