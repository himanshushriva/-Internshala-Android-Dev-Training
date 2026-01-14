package com.example.bookhub2025.fragment

import android.app.Activity
import android.content.Context
import android.os.AsyncTask
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.RelativeLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.bookhub2025.R
import com.example.bookhub2025.adapter.FavouritesRecyclerAdapter
import com.example.bookhub2025.database.BookDatabase
import com.example.bookhub2025.database.BookEntity
import com.google.android.material.progressindicator.CircularProgressIndicator

class FavouritesFragment : Fragment() {

    lateinit var rvFavourites: RecyclerView
    lateinit var plFavourites: RelativeLayout
    lateinit var pbFavourites: CircularProgressIndicator

    lateinit var favRecyclerAdapter: FavouritesRecyclerAdapter
    lateinit var favLayoutManager: RecyclerView.LayoutManager

    //lateinit var favBookList: List<BookEntity>
    //var favBookList = listOf<BookEntity>()
    var favBookList: List<BookEntity> = listOf()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_favourites, container, false)

        rvFavourites = view.findViewById(R.id.rvFavourites)
        plFavourites = view.findViewById(R.id.plFavourites)
        pbFavourites = view.findViewById(R.id.pbFavourites)

        favBookList = RetrieveFavBooks(activity as Context).execute().get()

        if (activity != null) {
            plFavourites.visibility = View.GONE

            favRecyclerAdapter = FavouritesRecyclerAdapter(activity as Context/*context as Context*/, favBookList)
            rvFavourites.adapter = favRecyclerAdapter

            favLayoutManager = GridLayoutManager(activity as Context, 2)
            rvFavourites.layoutManager = favLayoutManager
        }

        return view
    }

    class RetrieveFavBooks(val context: Context): AsyncTask<Void, Void, List<BookEntity>>() {

        override fun doInBackground(vararg params: Void?): List<BookEntity>? {
            val dbFavBooks = Room.databaseBuilder(context, BookDatabase::class.java, "books-db").build()
            val allFavBooks = dbFavBooks.bookDao().getAllBooks()
            dbFavBooks.close()
            return allFavBooks
        }
    }

}