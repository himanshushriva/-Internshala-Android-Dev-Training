package com.example.avengerswosp

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class AvengersActivity : AppCompatActivity() {

    var titleName: String? = "Avengers"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.scrollview_profiles)

        if (intent != null) {
            titleName = intent.getStringExtra("Name")
        }

        title = titleName
    }

}
