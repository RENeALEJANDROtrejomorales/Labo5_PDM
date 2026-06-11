package com.example.laboratorio4.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.laboratorio4.model.Task
import androidx.room.TypeConverters

@Database(
    entities = [Task::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

}