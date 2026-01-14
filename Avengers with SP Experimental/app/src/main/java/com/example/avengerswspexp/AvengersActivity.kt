package com.example.avengerswspexp

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class AvengersActivity : AppCompatActivity() {

    var titleName: String? = ""
    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.scrollview_profiles)

        sharedPreferences = getSharedPreferences("Avenger", MODE_PRIVATE)

        titleName = sharedPreferences.getString("Title", "The Avengers")

        title = titleName
    }
}