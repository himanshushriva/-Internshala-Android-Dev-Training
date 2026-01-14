package com.example.bookhub2025.activity

import android.app.Application
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.res.Resources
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
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.room.Room
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.bookhub2025.R
import com.example.bookhub2025.database.BookDatabase
import com.example.bookhub2025.database.BookEntity
import com.example.bookhub2025.model.Book
import com.example.bookhub2025.util.ConnectionManager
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

    var bookId: String? = "100"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_description)

        txtBookName = findViewById(R.id.txtBookName)
        txtBookAuthor = findViewById(R.id.txtBookAuthor)
        txtBookPrice = findViewById(R.id.txtBookPrice)
        txtBookRating = findViewById(R.id.txtBookRating)
        imgBookImage = findViewById(R.id.imgBookImage)
        txtBookDesc = findViewById(R.id.txtBookDesc)
        btnAddToFav = findViewById(R.id.btnAddToFav)

        progressBar = findViewById(R.id.progressBar)
        progressLayout.visibility = View.VISIBLE

        progressLayout = findViewById(R.id.progressLayout)
        progressLayout.visibility = View.VISIBLE

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Book Details"

        if (intent != null) {
            bookId = intent.getStringExtra("book_id")
            //bookId = intent.extras?.getString("book_id")
        } else
            Toast.makeText(
                this@DescriptionActivity,
                "Some unexpected error occurred!",
                Toast.LENGTH_SHORT
            ).show()

        if (bookId == "100") {
            finish()
            Toast.makeText(this, "Some unexpected error occurred!", Toast.LENGTH_SHORT).show()
        }

        val queue = Volley.newRequestQueue(this@DescriptionActivity)
        val url = "http://13.235.250.119/v1/book/get_book/"

        val jsonParams = JSONObject()
        jsonParams.put("book_id", bookId)

        if (ConnectionManager().checkConnectivity(this@DescriptionActivity)) {

            val jsonRequest = object : JsonObjectRequest(
                Request.Method.POST, url, jsonParams, Response.Listener {

                    try {
                        if (it.getBoolean("success")) {
                            val bookJsonObject = it.getJSONObject("book_data")
                            progressLayout.visibility = View.GONE

                            Picasso.get().load(bookJsonObject.getString("book_image"))
                                .error(R.drawable.default_book_cover).into(imgBookImage)
                            txtBookName.text = bookJsonObject.getString("name")
                            txtBookAuthor.text = bookJsonObject.getString("author")
                            txtBookPrice.text = bookJsonObject.getString("price")
                            txtBookRating.text = bookJsonObject.getString("rating")
                            txtBookDesc.text = bookJsonObject.getString("description")

                            val bookEntity: BookEntity = BookEntity(        //We don't need bookEntity for mode 1 in DBAsyncTask, we only need book_id/bookId but we need bookEntity for insert(mode 2) and delete(mode 3)
                                bookId/*?.toInt()*/ as Int,        //we only need book_id/bookId but we need bookEntity for insert(mode 2) and delete(mode 3)
                                txtBookName.text.toString(),    //So we send the whole bookEntity and will extract book_id there for mode 1
                                txtBookAuthor.text.toString(),
                                txtBookPrice.text.toString(),
                                txtBookRating.text.toString(),
                                txtBookDesc.text.toString(),
                                bookJsonObject.getString("book_image")      //We are adding bookImage as url, wherever or whenever we need the image we load it with Picasso
                            )

                            //sending whole bookEntity for mode 1 but we only need book_id to perform this function
                            val checkFavBook = DBAsyncTask(/*this*/applicationContext, bookEntity, 1).execute()/*.get()*/  //this execute() method will start the background process. It will only execute the task but get() method will give us the result.

                            val isFav = checkFavBook.get()  //This get() method will return the result of mode 1's task getBookById

                            if (isFav) {
                                btnAddToFav.text = "Remove from Favourites"
                                //Check which one works (from below lines)
                                btnAddToFav.setBackgroundResource(R.color.favorite_book_color)
                                btnAddToFav.setBackgroundColor(applicationContext.getColor(R.color.favorite_book_color))
                                btnAddToFav.setBackgroundColor(ContextCompat.getColor(applicationContext, R.color.favorite_book_color))

                            } else {
                                btnAddToFav.text = "Add to Favourites"
                                //btnAddToFav.setBackgroundColor(R.color.favorite_book_color)
                                //btnAddToFav.setBackgroundColor(getResources().getColor(R.color.favorite_book_color))
                                btnAddToFav.setBackgroundColor(getResources().getColor(R.color.favorite_book_color,
                                    resources.newTheme()))
                            }

                            btnAddToFav.setOnClickListener {
                                if (!DBAsyncTask(applicationContext, bookEntity, 1).execute().get()) {  // This block will execute if the book is not(!) in the favourites or we can say "!" negates the result of this this task, if it is false it changes it to true (to execute the "if" block)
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

                        } else {
                            Toast.makeText(
                                this@DescriptionActivity,
                                "Some error occurred!",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } catch (e: JSONException) {
                        Toast.makeText(
                            this@DescriptionActivity,
                            "Some error occurred!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                },
                Response.ErrorListener {
                    println("check if and why here an error is showing")
                    if (DescriptionActivity()!=null) {              //M4T10V2 -> 6:30 learner activity
                        Toast.makeText(
                            this@DescriptionActivity,
                            "Volley error $it occurred!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                }) {
                override fun getHeaders(): MutableMap<String, String> {
                    val headers = HashMap<String, String>()
                    headers["Content-type"] = "application/json"
                    headers["token"] = "9bf534118365f1"   // "13714ab03e5a4d"
                    return headers
                }

            }
        } else {
            val dialog = AlertDialog.Builder(this@DescriptionActivity)
            dialog.setTitle("Error")
            dialog.setMessage("Internet connection is not found")
            dialog.setPositiveButton(
                "Open Settings",
                DialogInterface.OnClickListener { dialog, which ->
                    val intent = Intent(Settings.ACTION_WIRELESS_SETTINGS)
                    startActivity(intent)
                    finish()
                })
            dialog.setNegativeButton("Exit", DialogInterface.OnClickListener { dialog, which ->
                finishAffinity()
                //ActivityCompat.finishAffinity(this@DescriptionActivity)
            })
            dialog.create()
            dialog.show()
        }   //Alert Dialog
    }


    //Creating this class here because a class(DescriptionActivity class) cannot inherit from more than one class.
    //@Deprecated("Deprecated in Java")
    class DBAsyncTask(val context: Context, val bookEntity: BookEntity, val mode: Int) :
        AsyncTask<Void, Void, Boolean>() {

        // Mode 1 -> Check DB if the is favourite or not
        // Mode 2 -> Save the book into DB as favourite
        // Mode 3 -> Remove the favourite book

        val db/*: BookDatabase*/ = Room.databaseBuilder(context, BookDatabase::class.java, "books-db").build() //Why we need "::class.java" in this line?

        //@Deprecated("Deprecated in Java")
        override fun doInBackground(vararg params: Void?): Boolean? {

            when (mode) {
                // Mode 1 -> Check DB if the book is favourite or not
                1 -> {
                    val book: BookEntity? = db.bookDao()
                        .getBookById(bookEntity.book_id.toString())   //.getBookById("${bookEntity.book_id}")
                    db.close()
                    return book != null
                }

                // Mode 2 -> Save the book into DB as favourite
                2 -> {
                    db.bookDao().insertBook(bookEntity)
                    db.close()
                    return true
                }

                // Mode 3 -> Remove the book from favourites(database)
                3 -> {
                    db.bookDao()
                        .deleteBook(bookEntity)     //What if I delete this code block, without implementing all the abstract functions of BookDao interface which is (BookDao interface) implemented by abstract fun bookDao(): bookDao
                    db.close()
                    return true
                }
            }

            return false        //return false because the return of doInBackground() function is Boolean?, so if non of the conditions of when statement is true then we want to send/return the function "false".
        }
    }
}