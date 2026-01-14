package com.example.avengers2025

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedPreferences = getSharedPreferences(getString(R.string.preference_file_name), Context.MODE_PRIVATE)

        setContentView(R.layout.scrollview_profiles)

        title = sharedPreferences.getString("Title", "The Avengers")


        /*if (intent != null) {
            titleName = intent.getStringExtra("Name")
        }*/


        /*if (intent.hasExtra("Title")) {
            title = intent.getStringExtra("Title")
        } else {
            title = "The Avengers"
        }*/


    }
}