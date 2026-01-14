package com.example.avengers2025

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.Editable
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    lateinit var etMobileNumber: EditText
    lateinit var etPassword: EditText
    lateinit var btnLogin: Button
    lateinit var txtFogotPassword: TextView
    lateinit var txtRegister: TextView

    val validMobileNumber = "0123456789"
    val validPassword = arrayOf("tony", "steve", "bruce", "thanos", "hrs")

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedPreferences = getSharedPreferences(getString(R.string.preference_file_name), Context.MODE_PRIVATE)

        val isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false)

        setContentView(R.layout.activity_login)

        if (isLoggedIn) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        title = "Log In"

        etMobileNumber = findViewById(R.id.etMobileNumber)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        txtFogotPassword = findViewById(R.id.txtForgotPassword)
        txtRegister = findViewById(R.id.txtRegister)

        btnLogin.setOnClickListener {

            val mobileNumber = etMobileNumber.text.toString()
            val password = etPassword.text.toString()
            var nameOfAvenger: String

            if (mobileNumber == validMobileNumber) {

                val intent = Intent(this@LoginActivity, MainActivity::class.java)

                if (password == validPassword[0]) {
                    nameOfAvenger = "Tony Stark"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                } else if (password == validPassword[1]) {
                    nameOfAvenger = "Captain America"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                } else if (password == validPassword[2]) {
                    nameOfAvenger = "The Hulk"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                } else if (password == validPassword[3]) {
                    nameOfAvenger = "The Avengers"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Wrong Password", Toast.LENGTH_SHORT).show()
                }

            } else {
                Toast.makeText(this, "Wrong Mobile Number", Toast.LENGTH_SHORT).show()
            }

        }

    }

    override fun onPause() {
        super.onPause()
        finish()
    }

    fun savePreferences(title: String) {
        sharedPreferences.edit().putBoolean("isLoggedIn", true).apply()
        sharedPreferences.edit().putString("Title", title).apply()
    }
}