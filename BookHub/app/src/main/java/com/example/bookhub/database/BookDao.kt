package com.example.bookhub.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface BookDao {

    @Insert
    fun insertBook(bookEntity: BookEntity)

    @Delete
    fun deleteBook(bookEntity: BookEntity)

    @Query("SELECT * FROM books")
    fun getAllBooks(): List<BookEntity>     // What if we change books(that is table name in BookEntity) to Books

    @Query("SELECT * FROM books WHERE book_id = :bookId")   // This ':' before bookId will tell the compile that bookId's value will be come from function written below.
    fun getBookById(bookId: String) : BookEntity            // Here bookId's value will be given from where this function will be called
    // This function will give result when bookEntity is present with bookId in the database else it will return null
}