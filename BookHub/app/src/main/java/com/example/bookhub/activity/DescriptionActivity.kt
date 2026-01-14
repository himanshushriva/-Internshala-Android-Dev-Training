package com.example.bookhub.activity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.AsyncTask
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.MainThread
import androidx.annotation.WorkerThread
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.room.Room
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.bookhub.R
import com.example.bookhub.database.BookDatabase
import com.example.bookhub.database.BookEntity
import com.example.bookhub.util.ConnectionManager
import com.squareup.picasso.Picasso
import org.json.JSONException
import org.json.JSONObject

class DescriptionActivity : AppCompatActivity() {

    lateinit var txtBookName: TextView
    lateinit var txtBookAuthor: TextView
    lateinit var txtBookPrice: TextView
    lateinit var txtBookRating: TextView
    lateinit var imgBookImage: ImageView
    lateinit var txtBookDesc: TextView
    lateinit var btnAddToFav: Button
    lateinit var progressBar: ProgressBar
    lateinit var progressLayout: RelativeLayout
    lateinit var toolbar: Toolbar

    var bookId: String? = "100"  //Random value

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_BookHub)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_description)
        //title = "Book Description"    //It won't work because this 'title' variable set the title into ActionBar not in Toolbar.

        txtBookName = findViewById(R.id.txtBookName)
        txtBookAuthor = findViewById(R.id.txtBookAuthor)
        txtBookPrice = findViewById(R.id.txtBookPrice)
        txtBookRating = findViewById(R.id.txtBookRating)
        imgBookImage = findViewById(R.id.imgBookImage)
        txtBookDesc = findViewById(R.id.txtBookDesc)
        btnAddToFav = findViewById(R.id.btnAddToFav)

        progressBar = findViewById(R.id.progressBar)
        progressBar.visibility = View.VISIBLE
        progressLayout = findViewById(R.id.progressLayout)
        progressLayout.visibility = View.VISIBLE

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Book Detail"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        //println("BookId is: ${intent.getStringExtra("book_id")}")

        if (intent != null) {
            bookId = intent.getStringExtra("book_id")
            //Toast.makeText(this, "$bookId", Toast.LENGTH_SHORT).show()    //to check that if we are getting "book_Id" from FavoriteRecyclerAdapter or not.
        } else {
            finish()
            Toast.makeText(
                this@DescriptionActivity,
                "Some unexpected error occurred!",
                Toast.LENGTH_SHORT
            ).show()
        }

        if (bookId == "100") {
            finish()
            Toast.makeText(
                this@DescriptionActivity,
                "Some unexpected error occurred!",
                Toast.LENGTH_SHORT
            ).show()
        }

        val queue = Volley.newRequestQueue(this@DescriptionActivity)
        val url = "http://13.235.250.119/v1/book/get_book/"

        val jsonParams = JSONObject()
        jsonParams.put("book_id", bookId)

        if (ConnectionManager().checkConnectivity(this@DescriptionActivity)) {

            val jsonRequest = object : JsonObjectRequest(Request.Method.POST, url, jsonParams, Response.Listener {

                    try {
                        val success = it.getBoolean("success")
                        if (success) {
                            val bookJsonObject = it.getJSONObject("book_data")
                            progressLayout.visibility = View.GONE

                            val bookImageUrl = bookJsonObject.getString("image")

                            Picasso.get().load(bookJsonObject.getString("image"))
                                .error(R.drawable.default_book_cover).into(imgBookImage)
                            txtBookName.text = bookJsonObject.getString("name")
                            txtBookAuthor.text = bookJsonObject.getString("author")
                            txtBookPrice.text = bookJsonObject.getString("price")
                            txtBookRating.text = bookJsonObject.getString("rating")
                            txtBookDesc.text = bookJsonObject.getString("description")

                            //Using Room Database
                            //Move val bookImageUrl = bookJsonObject.getString("image") here
                            val bookEntity = BookEntity(  // This variable is an object of BookEntity class
                                bookId?.toInt() as Int,
                                txtBookName.text.toString(),
                                txtBookAuthor.text.toString(),
                                txtBookPrice.text.toString(),
                                txtBookRating.text.toString(),
                                txtBookDesc.text.toString(),
                                bookImageUrl    //imgBookImage in the place of bookImage in EntityClass
                            )

                            // I was getting error(exception) here if not using kapt, using annotationProcessor instead
                            val checkFav = DBAsyncTask(applicationContext, bookEntity, 1).execute()
                            val isFav = checkFav.get()  // This get function will tell if background process result is true or false
                            if (isFav) {
                                /*btnAddToFav.text = "Remove from Favourites"
                                val favColor = ContextCompat.getColor(applicationContext, R.color.colorFavourite)
                                btnAddToFav.setBackgroundColor(favColor)
                            } else {        // here we can skip else block because what we are doing here is already set into this button
                                btnAddToFav.text = "Add to Favourites"
                                val noFavColor = ContextCompat.getColor(applicationContext, R.color.coolBlue)
                                btnAddToFav.setBackgroundColor(noFavColor)*/

                                btnAddToFav.text = "Remove from Favourites"
                                val favColor = ContextCompat.getDrawable(applicationContext, R.drawable.background_button_fav_color)
                                btnAddToFav.setBackground(favColor)
                            } else {        // here we can skip else block because what we are doing here is already set into this button
                                btnAddToFav.text = "Add to Favourites"
                                val noFavColor = ContextCompat.getDrawable(applicationContext, R.drawable.background_button)
                                btnAddToFav.setBackground(noFavColor)
                            }

                             btnAddToFav.setOnClickListener {
                                if (!DBAsyncTask(applicationContext, bookEntity, 1).execute().get()) {  // This block will execute if the book is not(!) in the favourites
                                    val async = DBAsyncTask(applicationContext, bookEntity, 2).execute()
                                    val result = async.get()
                                    if (result) {
                                        Toast.makeText(this@DescriptionActivity, "${txtBookName.text} added to favourites", Toast.LENGTH_SHORT).show()

                                        btnAddToFav.text = "Remove from Favourites"
                                        /*val favColor = ContextCompat.getColor(applicationContext, R.color.colorFavourite)
                                        btnAddToFav.setBackgroundColor(favColor)*/
                                        val favColor = ContextCompat.getDrawable(applicationContext, R.drawable.background_button_fav_color)
                                        btnAddToFav.setBackground(favColor)
                                    } else {
                                        Toast.makeText(this@DescriptionActivity, "Some error occurred!", Toast.LENGTH_SHORT).show()
                                    }
                                }
                                else {
                                    val async = DBAsyncTask(applicationContext, bookEntity, 3).execute()
                                    val result = async.get()
                                    if (result) {
                                        Toast.makeText(this@DescriptionActivity, "${txtBookName.text} removed from favourites", Toast.LENGTH_SHORT).show()
                                        btnAddToFav.text = "Add to Favourites"
                                        /*val noFavColor = ContextCompat.getColor(applicationContext, R.color.coolBlue)
                                        btnAddToFav.setBackgroundColor(noFavColor)*/
                                        val noFavColor = ContextCompat.getDrawable(applicationContext, R.drawable.background_button)
                                        btnAddToFav.setBackground(noFavColor)
                                    } else {
                                        Toast.makeText(applicationContext, "Some error occurred!", Toast.LENGTH_SHORT)
                                            .show()
                                    }
                                }
                            }

                            /*btnAddToFav.setOnClickListener {
                                Toast.makeText(this, "Clicked", Toast.LENGTH_SHORT).show()
                            }*/

                        } else {
                            println("check why here an error is showing")
                            Toast.makeText(this, "Some error has occurred!!!", Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(
                            this@DescriptionActivity,
                            "Some unexpected errorrr occurred",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                }, Response.ErrorListener {
                    Toast.makeText(this@DescriptionActivity, "Volley error $it", Toast.LENGTH_SHORT)
                        .show()
                }) {
                    override fun getHeaders(): MutableMap<String, String> {
                        val headers = HashMap<String, String>()
                        headers["Content-type"] = "application/json"
                        headers["token"] = "9bf534118365f1"   // "13714ab03e5a4d"
                        return headers
                    }
                }
            //Here we're adding queue(object of RequestQueue class) into RequestQueue to request for data from server using Volley Library
            queue.add(jsonRequest)  //queue is of RequestQueue type     //Here we're adding queue in jsonObjectRequest to request for data from server using Volley Library
            //I forgot to write this above line(queue.add(jsonRequest)) which is not shown in the course, that put me in a trouble. I spend half of the day to find the reason of the error.
        } else {
            // Internet is not available
            val dialog = AlertDialog.Builder(this@DescriptionActivity)
            dialog.setTitle("Error")
            dialog.setMessage("Internet Connection is not Found")
            dialog.setPositiveButton("Open Setting") { text, listener ->
                val settingIntent =
                    Intent(Settings.ACTION_WIRELESS_SETTINGS)   // This is Implicit Intent
                startActivity(settingIntent)
                finish()
            }
            dialog.setNegativeButton("Exit") { text, listener ->
                //finish()    // It will finish only the current activity, but ActivityCompat.finishAffinity(this@DescriptionActivity) will finish all the running activity at once.
                ActivityCompat.finishAffinity(this@DescriptionActivity)     // To close the app completely. It will close all the running Activity with just a single line of code.
            }
            dialog.create()
            dialog.show()
        }
    }


    class DBAsyncTask(val context: Context, val bookEntity: BookEntity, val mode: Int) : AsyncTask<Void, Void, Boolean>() {   // Study constructor and parameters in java to understand <Void, Void, Boolean>

        /*
        Mode 1 -> Check DB if the book is favourite or not
        Mode 2 -> Save the book into Db as favourite
        Mode 3 -> Remove the favourite book
        * */

        val db = Room.databaseBuilder(context, BookDatabase::class.java, "books-db").build()

        @Deprecated("Deprecated in Java")
        override fun doInBackground(vararg params: Void?): Boolean {    // Abstract functions of a parent class is mandatory to implement in child class

            when(mode) {
                1 -> {
                    // Check DB if the book is favourite or not
                    val book: BookEntity? = db.bookDao().getBookById(bookEntity.book_id.toString())     //// This function(getBookById()) will give result when bookEntity is present with bookId in the database else it will give null
                    db.close()
                    return book != null     // If this function's return value is null then it will return false otherwise it will return true
                }
                2 -> {
                    // Save the book into Db as favourite
                    db.bookDao().insertBook(bookEntity)
                    db.close()
                    return true // Here we will return true if/when this block's job is done

                }
                3 -> {
                    // Remove the favourite book
                    db.bookDao().deleteBook(bookEntity)
                    db.close()
                    return true
                }
            }

            return false
        }

    }
}