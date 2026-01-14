package com.example.bookhub2025.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(/*entities =*/ [BookEntity::class], version = 1)
abstract class BookDatabase : RoomDatabase() {

    //here bookDao function is like an object which can use all the function of BookDao interface
    abstract fun bookDao(): BookDao

}