package com.example.bookhub.fragment

import android.app.Activity
import android.content.Context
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
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.bookhub.adapter.DashboardRecyclerAdapter
import com.example.bookhub.R
import com.example.bookhub.model.Book
import com.example.bookhub.util.ConnectionManager
import org.json.JSONException
import java.util.Collections

class DashboardFragment : Fragment() {

    lateinit var recyclerDashboard: RecyclerView
    lateinit var layoutManager: RecyclerView.LayoutManager

    //lateinit var btnCheckInternet: Button

    //val bookList = arrayListOf("P.S. I love You", "The Great Gatsby", "Anna Karenina", "Madame Bovary", "War and Peace", "Lolita", "Middlemarch", "The Adventures of Huckleberry Finn", "Moby—Dick", "The Lord of the Rings")

    lateinit var recyclerAdapter: DashboardRecyclerAdapter

    lateinit var progressLayout: RelativeLayout
    lateinit var progressBar: ProgressBar

    /*val bookInfoList = arrayListOf<Book>(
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

    val bookInfoList = arrayListOf<Book>()      //empty ArrayList for json array

    var ratingComparator = Comparator<Book> {book1, book2 ->

        if (book1.bookRating.compareTo(book2.bookRating, true) == 0) {  //if rating is same(means compareTo value is 0)
            book2.bookName.compareTo(book1.bookName, true)              //then compare the book name and set them in un-alphabetical order(Z to A)
            //here book2 with book1 will arrange the book with same rating in alphabetical order (A to Z)
        } else {
            book1.bookRating.compareTo(book2.bookRating, true)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_dashboard, container, false)
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        // This method is only used in fragment, in activity file compiler will automatically set the option menu using onCreateOptionsMenu() without the need of using this method
        setHasOptionsMenu(true) // It will set the option menu on the toolbar

        recyclerDashboard = view.findViewById(R.id.recyclerDashboard)

        progressLayout = view.findViewById(R.id.progresslayout)
        progressBar = view.findViewById(R.id.progressbar)
        progressLayout.visibility = View.VISIBLE

        //btnCheckInternet = view.findViewById(R.id.btnCheckInternet)

        /*btnCheckInternet.setOnClickListener {
            if (ConnectionManager().checkConnectivity(activity as Context)) {
                // Internet is available
                val dialog = AlertDialog.Builder(activity as Context)
                dialog.setTitle("Success")
                dialog.setMessage("Internet Connection Found")
                dialog.setPositiveButton("Ok") {text, listener ->
                    // Do Nothing
                }
                dialog.setNegativeButton("Cancel") {text, listener ->
                    // Do Nothing
                }
                dialog.create()
                dialog.show()

            } else {
                // Internet is not available
                val dialog = AlertDialog.Builder(activity as Context)
                dialog.setTitle("Error")
                dialog.setMessage("Internet Connection is not Found")
                dialog.setPositiveButton("Ok") {text, listener ->
                    // Do Nothing
                }
                dialog.setNegativeButton("Cancel") {text, listener ->
                    // Do Nothing
                }
                dialog.create()
                dialog.show()
            }
        }*/

        layoutManager = LinearLayoutManager(activity)


        //GET request for the list of books
        val queue = Volley.newRequestQueue(activity /*as Context*/)
        val url = "http://13.235.250.119/v1/book/fetch_books/"  //This URL is of the API created by Internshala instructor.

        if (ConnectionManager().checkConnectivity(activity as Context)) {

            // here jsonObjectRequest is an anonymous object of JsonObjectRequest Class
            val jsonObjectRequest = object : JsonObjectRequest(Request.Method.GET, url, null, Response.Listener{
                // Here in the Response.Listener we will handle the response
                //println("Response is $it")

                try {
                    progressLayout.visibility = View.GONE
                    val success = it.getBoolean("success")

                    if (success) {
                        val data = it.getJSONArray("data")

                        for (i in 0 until data.length()) {
                            val bookJsonObject = data.getJSONObject(i)
                            val bookObject = Book(
                                bookJsonObject.getString("book_id"),
                                bookJsonObject.getString("name"),
                                bookJsonObject.getString("author"),
                                bookJsonObject.getString("rating"),
                                bookJsonObject.getString("price"),
                                bookJsonObject.getString("image"),
                            )
                            bookInfoList.add(bookObject)

                            recyclerAdapter = DashboardRecyclerAdapter(activity as Context, bookInfoList)

                            recyclerDashboard.adapter = recyclerAdapter
                            recyclerDashboard.layoutManager = layoutManager

                            //To add divider between items of recycler view
                            /*recyclerDashboard.addItemDecoration(
                                DividerItemDecoration(
                                    recyclerDashboard.context,
                                    (layoutManager as LinearLayoutManager).orientation
                                )
                            )*/
                        }
                    } else {
                        Toast.makeText(activity as Context, "Some error has occurred!!!", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: JSONException) {
                    Toast.makeText(activity as Context, "Some unexpected error occurred", Toast.LENGTH_LONG).show()
                }



            }, Response.ErrorListener{
                // here we will handle the errors
                // println("Error is $it")
                if (activity != null) {
                Toast.makeText(activity as Context, "Network Error! Kindly Check Your Internet Connection " /*"Volley error occurred"*/, Toast.LENGTH_LONG).show()   // I created this toast
                }

            }) {
                override fun getHeaders(): MutableMap<String, String> {
                    val headers = HashMap<String, String>()
                    headers["Content-type"] = "application/json"    // Content-type == Content-Type
                    headers["token"] = "9bf534118365f1"
                    return headers
                    //return super.getHeaders()     // This return expression is not working
                }
            }
            queue.add(jsonObjectRequest)    // Adding queue in jsonObjectRequest to request for data from server using Volley Library


        } else {
            // Internet is not available
            val dialog = AlertDialog.Builder(activity as Context)
            dialog.setTitle("Error")
            dialog.setMessage("Internet Connection is not Found")
            dialog.setPositiveButton("Open Setting") {text, listener ->
                val settingIntent = Intent(Settings.ACTION_WIRELESS_SETTINGS)   // This is Implicit Intent
                startActivity(settingIntent)
                activity?.finish()
            }
            dialog.setNegativeButton("Exit") {text, listener ->
                ActivityCompat.finishAffinity(activity as Activity)     // To close the app completely. It will close all the running Activity with just a single line of code.
            }
            dialog.create()
            dialog.show()
        }

        return view
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater?.inflate(R.menu.menu_dashboard, menu)

        //super.onCreateOptionsMenu(menu, inflater)     //here, this line will return default behaviour of this function that we don't want here. We want to customize the function and its return value.
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        val id = item.itemId

        if (id == R.id.action_sort) {
            Collections.sort(bookInfoList, ratingComparator)    //It will sort the list in increasing manner
            bookInfoList.reverse()  //It will reverse the list to appear in decreasing manner
        }
        recyclerAdapter.notifyDataSetChanged()

        return super.onOptionsItemSelected(item)
    }
}