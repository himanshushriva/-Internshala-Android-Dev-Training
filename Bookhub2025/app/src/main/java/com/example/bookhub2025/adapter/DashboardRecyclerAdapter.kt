package com.example.bookhub2025.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Recycler
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.bookhub2025.R
import com.example.bookhub2025.activity.DescriptionActivity
import com.example.bookhub2025.model.Book
import com.squareup.picasso.Picasso

class DashboardRecyclerAdapter(val context: Context, val itemList: ArrayList<Book>): RecyclerView.Adapter<DashboardRecyclerAdapter.DashboardViewHolder>() {

    class DashboardViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val txtBookName: TextView = view.findViewById(R.id.txtBookName)
        val txtBookAuthor: TextView = view.findViewById(R.id.txtBookAuthor)
        val txtBookPrice: TextView = view.findViewById(R.id.txtBookPrice)
        val txtBookRating: TextView = view.findViewById(R.id.txtBookRating)
        val imgBookImage: ImageView = view.findViewById(R.id.imgBookImage)

        val llContent = view.findViewById<LinearLayout>(R.id.llContent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DashboardViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.recycler_dashboard_single_row, parent, false)
        return DashboardViewHolder(view)
    }

    override fun getItemCount(): Int {
        return itemList.size
        //return itemCount
    }

    override fun onBindViewHolder(holder: DashboardViewHolder, position: Int) {
        /*val text = itemList[position]
        holder.textView.text = text*/

        val book = itemList[position]
        holder.txtBookName.text = book.bookName
        holder.txtBookAuthor.text = book.bookAuthor
        holder.txtBookPrice.text = book.bookPrice
        holder.txtBookRating.text = book.bookRating
        //holder.imgBookImage.setImageResource(book.bookImage)
        Picasso.get().load(book.bookImage).error(R.drawable.default_book_cover).into(holder.imgBookImage)   //error method is used for showing default image if image being failed to load the image (the reason could be picasso, Json response not having proper link etc.
        //Picasso.get().load(book.bookImage).to(holder.imgBookImage)
        //Picasso.get().load(book.bookImage) to holder.imgBookImage

        //holder.imgBookImage.setBackgroundResource(book.bookImage)

        holder.llContent.setOnClickListener {
            //Toast.makeText(context, "Clicked on ${book.bookName}", Toast.LENGTH_SHORT).show()
            val intent = Intent(context as Context, DescriptionActivity::class.java)
            intent.putExtra("book_id", book.bookId)
            (context as Context).startActivity(intent)      //remove useless cast
        }
    }
}