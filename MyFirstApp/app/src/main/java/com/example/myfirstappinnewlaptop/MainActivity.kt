package com.example.myfirstappinnewlaptop

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContentView(R.layout.activity_main_relative_layout)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
    }

    override fun onStart() {
        super.onStart()
        println("onStart is called")
    }

    override fun onResume() {
        super.onResume()
        println("onResume is called")
    }

    override fun onPause() {
        super.onPause()
        println("onPause is called")
    }

    override fun onStop() {
        super.onStop()
        println("onStop is called")
    }

    override fun onRestart() {
        super.onRestart()
        println("onRestart is called")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("onDestroy is called")
    }
}
