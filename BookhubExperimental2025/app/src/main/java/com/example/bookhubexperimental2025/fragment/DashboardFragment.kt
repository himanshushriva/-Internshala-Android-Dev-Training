package com.example.bookhubexperimental2025.fragment

import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.LayoutInflaterCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.bookhubexperimental2025.R
import com.example.bookhubexperimental2025.adapter.DashboardRecyclerAdapter
import com.example.bookhub2025.model.Book
import com.example.bookhub2025.util.ConnectionManager
import org.json.JSONObject

class DashboardFragment : Fragment() {

    lateinit var recyclerDashboard: RecyclerView
    lateinit var layoutManager: RecyclerView.LayoutManager

    lateinit var recyclerAdapter: DashboardRecyclerAdapter

    lateinit var btnCheckInternet: Button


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

    lateinit var bookInfoList: ArrayList<Book>

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        btnCheckInternet = view.findViewById(R.id.btnCheckInternet)
        btnCheckInternet.setOnClickListener {
            if (ConnectionManager().checkConnectivity(activity as Context)) {
                //Internet is available
                val dialog = AlertDialog.Builder(activity as Context)
                dialog.setTitle("Success")
                dialog.setMessage("Internet connection found")
                /*dialog.setPositiveButton("Ok", DialogInterface.OnClickListener { dialog, which ->

                })*/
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
        }

        recyclerDashboard = view.findViewById(R.id.recyclerView)
        layoutManager = LinearLayoutManager(activity/*context*/)


        val queue = Volley.newRequestQueue(activity as Context /*context*/)

        val url = "http://13.235.250.119/v1/book/fetch_books/"      //A URL is always a string.

        val jsonObjectRequest = object : JsonObjectRequest(
            Request.Method.GET, url, null, Response.Listener {  //Are we getting JSONObject here or JSONArrayObject because "it" is referring to JSONObject!?
                // Here we will be handle the response
                //println("The API response is: $it")
                println("response is: $it")
                println("Crashes after below line")
                val success = it.getBoolean("success")
                println("Crashed")

                if (success) {
                    val data = it.getJSONArray("data")
                    //val JSONObject = it.getJSONObject("")
                    for (i in 0 until data.length()) {
                        //val JSONObject = i    //Here i is 0,1,2,3 etc so we don't get JSONObject
                        //val jsonObject = data[i]
                        val bookJsonObject = data.getJSONObject(i)
                        val bookObject = Book(
                            bookJsonObject.getString("book_id"),  //check if what happens when we type these names wrong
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

            }, Response.ErrorListener {
                //Here we will be handle the errors
                println("The error is: $it")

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

        return view

    }


}