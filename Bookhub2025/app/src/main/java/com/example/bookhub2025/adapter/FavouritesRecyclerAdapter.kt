package com.example.bookhub2025.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.bookhub2025.R
import com.example.bookhub2025.activity.DescriptionActivity
import com.example.bookhub2025.database.BookEntity
import com.squareup.picasso.Picasso

class FavouritesRecyclerAdapter(val context: Context, val favBookList: List<BookEntity>): RecyclerView.Adapter<FavouritesRecyclerAdapter.FavouritesViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavouritesViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.recycler_favourite_single_row, parent, false)
        return FavouritesViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavouritesViewHolder, position: Int) {
        val favBook = favBookList[position]     //Here, favBook is a single unit of favBookList which is of List of BookEntity
        Picasso.get().load(favBook.bookImage).error(R.drawable.default_book_cover).into(holder.imgBookImage)
        holder.txtBookName.text = favBook.bookName
        holder.txtBookAuthor.text = favBook.bookAuthor
        holder.txtBookPrice.text = favBook.bookPrice
        holder.txtBookRating.text = favBook.bookRating

        holder.cardView.setOnClickListener {
            context.startActivity(
                Intent(
                    context/*MainActivity()*/,
                    DescriptionActivity::class.java
                ).putExtra("book_id", favBook.book_id.toString())
            )
        }
    }

    override fun getItemCount(): Int {
        return favBookList.size
    }

    class FavouritesViewHolder(view: View): RecyclerView.ViewHolder(view) {

        val imgBookImage: ImageView = view.findViewById(R.id.imgFavBookImage)
        val txtBookName: TextView = view.findViewById(R.id.txtFavBookName)
        val txtBookAuthor: TextView = view.findViewById(R.id.txtFavBookAuthor)
        val txtBookPrice: TextView = view.findViewById(R.id.txtFavBookPrice)
        val txtBookRating: TextView = view.findViewById(R.id.txtFavBookRating)
        //val llContent: LinearLayout = view.findViewById(R.id.llFavContent)
        val cardView: CardView = view.findViewById(R.id.cardView)
    }

}
