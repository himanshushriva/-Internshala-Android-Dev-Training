package com.example.bookhub2025.fragment

import android.app.Activity
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.bookhub2025.R
import com.example.bookhub2025.adapter.DashboardRecyclerAdapter
import com.example.bookhub2025.model.Book
import com.example.bookhub2025.util.ConnectionManager
import org.json.JSONException
import org.json.JSONObject
import java.util.Collections

class DashboardFragment : Fragment() {

    lateinit var recyclerDashboard: RecyclerView
    lateinit var layoutManager: RecyclerView.LayoutManager

    lateinit var recyclerAdapter: DashboardRecyclerAdapter

    //lateinit var btnCheckInternet: Button

    lateinit var progressLayout: RelativeLayout
    lateinit var progressBar: ProgressBar


    /*val bookList = arrayListOf(
        "P.S. I love You",
        "The Great Gatsby",
        "Anna Karenina",
        "Madame Bovary",
        "War and Peace",
        "Lolita",
        "Middlemarch",
        "The Adventures of Huckleberry Finn",
        "Moby—Dick",
        "The Lord of the Rings"
    )*/

    /*val bookInfoList = arrayListOf<Book> (
        Book("P.S. I love You", "Cecelia Ahern", "Rs. 299", "4.5", R.drawable.ps_ily),
        Book("The Great Gatsby", "F. Scott Fitzgerald", "Rs. 399", "4.1", R.drawable.great_gatsby),
        Book("Anna Karenina", "Leo Tolstoy", "Rs. 199", "4.3", R.drawable.anna_kare),
        Book("Madame Bovary", "Gustave Flaubert", "Rs. 500", "4.0", R.drawable.madame),
        Book("War and Peace", "Leo Tolstoy", "Rs. 249", "4.8", R.drawable.war_and_peace),
        Book("Lolita", "Vladimir Nabokov", "Rs. 349", "3.9", R.drawable.lolita),
        Book("Middlemarch", "George Eliot", "Rs. 599", "4.2", R.drawable.middlemarch),
        Book("The Adventures of Huckleberry Finn", "Mark Twain", "Rs. 699", "4.5", R.drawable.adventures_finn),
        Book("Moby-Dick", "Herman Melville", "Rs. 499", "4.5", R.drawable.moby_dick),
        Book("The Lord of the Rings", "J.R.R Tolkien", "Rs. 749", "5.0", R.drawable.lord_of_rings)
    )*/

    //val bookInfoList = arrayListOf<Book>()      //empty ArrayList for json array
    lateinit var bookInfoList: ArrayList<Book>  //can we use "List<Book>" here?

    var ratingComparator = Comparator<Book> {book1, book2 ->
        if (book1.bookRating.compareTo(book2.bookRating, true) == 0) {      //If rating is same(0) then compare names to sort alphabetically
            book1.bookName.compareTo(book2.bookName, true)
        } else {
            book1.bookRating.compareTo(book2.bookRating, true)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        setHasOptionsMenu(true)         //to set sort icon(option menu) on the action bar   //We don't need this method when we add menu in an Activity, only Fragment needs this method.

        //btnCheckInternet = view.findViewById(R.id.btnCheckInternet)

        progressLayout = view.findViewById(R.id.progressLayout)
        progressBar= view.findViewById(R.id.progressBar)

        progressBar.visibility = View.VISIBLE

        /*btnCheckInternet.setOnClickListener {
            if (ConnectionManager().checkConnectivity(activity as Context)) {
                //Internet is available
                val dialog = AlertDialog.Builder(activity as Context)
                dialog.setTitle("Success")
                dialog.setMessage("Internet connection found")
                dialog.setPositiveButton("Ok", DialogInterface.OnClickListener { dialog, which ->       //different way to add positive button

                })
                dialog.setPositiveButton("Ok"){text, listener ->
                    // Action to perform after clicking the positive button
                }

                dialog.setNegativeButton("Cancel", { text, listener ->
                    // Action to perform after clicking the negative button
                })

                dialog.create()
                dialog.show()

            } else {
                //Internet is not available
                val dialog = AlertDialog.Builder(activity as Context)
                dialog.setTitle("Error")
                dialog.setMessage("Internet connection not found")
                dialog.setPositiveButton("Ok", DialogInterface.OnClickListener { dialog, which ->

                })
                dialog.setPositiveButton("Ok"){text, listener ->

                }

                dialog.setNegativeButton("Cancel", { text, listener ->

                })

                dialog.create()
                dialog.show()
            }
        }*/

        recyclerDashboard = view.findViewById(R.id.recyclerView)
        layoutManager = LinearLayoutManager(activity/*context*/)


        val queue = Volley.newRequestQueue(activity as Context /*context*/)

        val url = "http://13.235.250.119/v1/book/fetch_books/"      //A URL is always a string.

        if (ConnectionManager().checkConnectivity(activity as Context)) {

            val jsonObjectRequest = object : JsonObjectRequest(
                Request.Method.GET, url, null, Response.Listener {  //Are we getting JSONObject here or JSONArrayObject because "it" is referring to JSONObject!?
                    /*// Here we will be handle the response
                    //println("The API response is: $it")           //See and check whether "it" is JSONArray or JSONObject
                    println("response is: $it")
                    println("Crashes after below line")*/

                    //If an exception will occur we will catch it using try-catch block
                    try {
                        progressBar.visibility = View.GONE  //View.INVISIBLE
                        val success = it.getBoolean("success")
                        println("Crashed")

                        if (success) {
                            val data = it.getJSONArray("data")
                            //val jsonObject = it.getJSONObject("")
                            for (i in 0 until data.length()) {
                                //val jsonObject = i    //Here i is 0,1,2,3 etc so we don't get JSONObject
                                //val bookJsonObject = data[i]
                                val bookJsonObject = data.getJSONObject(i)
                                val bookObject = Book(
                                    bookJsonObject.getString("book_id"),  //check what happens when we type these key names wrong
                                    bookJsonObject.getString("name"),
                                    bookJsonObject.getString("author"),
                                    bookJsonObject.getString("rating"),
                                    bookJsonObject.getString("price"),
                                    bookJsonObject.getString("image")/*.toInt()*/
                                )
                                bookInfoList.add(bookObject)

                                recyclerAdapter = DashboardRecyclerAdapter(activity as Context, bookInfoList)   //As soon we get a response as JSONObject from server, we set it to RecyclerView using its adapter

                                recyclerDashboard.adapter = recyclerAdapter
                                recyclerDashboard.layoutManager = layoutManager

                                recyclerDashboard.addItemDecoration(
                                    DividerItemDecoration(
                                        recyclerDashboard.context,
                                        (layoutManager as LinearLayoutManager).orientation
                                    )
                                )

                            }
                            //What if we write above adapter code here
                        } else {
                            Toast.makeText(/*activity/context*/ activity as Context, "Some error occurred", Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: JSONException) {
                        Toast.makeText(activity as Context, "Some unexpected error has occurred!", Toast.LENGTH_SHORT).show()
                    }


                }, Response.ErrorListener {
                    //Here we will be handle the errors
                    println("The error is: $it")
                    if (activity!=null) {
                        Toast.makeText(activity as Context, "volley error occurred!", Toast.LENGTH_SHORT).show()
                    }

                }) {
                override fun getHeaders(): MutableMap<String, String> {
                    val headers = HashMap<String, String>()
                    headers["Content-Type"] = "application/json"    // Content-type == Content-Type
                    headers["token"] = "13714ab03e5a4d"
                    return headers
                    //return super.getHeaders()
                }
            }

            queue.add(jsonObjectRequest)    //add() function is used here like we used with strings

        } else {
            //Internet is not available
            val dialog = AlertDialog.Builder(activity as Context)
            dialog.setTitle("Error")
            dialog.setMessage("Internet connection not found")

            dialog.setPositiveButton("Open Settings"){text, listener ->
                val settingIntent = Intent(Settings.ACTION_WIRELESS_SETTINGS)
                startActivity(settingIntent)
                activity?.finish()
            }

            dialog.setNegativeButton("Exit", { text, listener ->
                ActivityCompat.finishAffinity(activity as Activity)
            })

            dialog.create()
            dialog.show()
        }


        return view

    }

    @Deprecated("Deprecated in Java")
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_dashboard, menu)
        //super.onCreateOptionsMenu(menu, inflater)
    }

    @Deprecated("Deprecated in Java")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val id = item.itemId
        if (id==R.id.action_sort) {
            Collections.sort(bookInfoList, ratingComparator)
            bookInfoList.reverse()
            //bookInfoList.reversed()
        }
        recyclerAdapter.notifyDataSetChanged()
        //recyclerAdapter.notifyItemChanged(R.id.action_sort)

        return super.onOptionsItemSelected(item)
    }

}