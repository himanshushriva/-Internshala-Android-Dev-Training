// Coded as per Internshala Course

package com.example.avengerswsp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class LoginActivity : AppCompatActivity() {

    lateinit var etMobileNumber: EditText
    lateinit var etPassword: EditText
    lateinit var btnLogin: Button
    lateinit var txtForgotPassword: TextView
    lateinit var txtRegister: TextView
    val validMobileNumber = "9876543210"
    val validPassword = arrayOf("tony", "steve", "bruce", "thanos")

    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        title = "Login"

        sharedPreferences = getSharedPreferences(getString(R.string.preferences_file_name), Context.MODE_PRIVATE)

        val isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false)

        if (isLoggedIn) {
            val intent = Intent(this@LoginActivity, AvengersActivity::class.java)
            startActivity(intent)
            finish()
        }

        etMobileNumber = findViewById(R.id.etMobileNumber)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        txtForgotPassword = findViewById(R.id.txtForgotPassword)
        txtRegister = findViewById(R.id.txtRegister)

        btnLogin.setOnClickListener {

            val mobileNumber = etMobileNumber.text.toString()
            val password = etPassword.text.toString()
            var nameOfAvenger: String
            val intent = Intent(this@LoginActivity, AvengersActivity::class.java)

            if(mobileNumber==validMobileNumber) {

                if(password == validPassword[0]) {

                    nameOfAvenger = "Iron Man"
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

                }

            } else {
                Toast.makeText(this@LoginActivity, "Incorrect Credentials", Toast.LENGTH_LONG).show()
            }
        }

    }

    override fun onPause() {
        super.onPause()
        finish()    // M3T7V3 1:00 -> finish() is used to finish the LoginActivity once it goes in pause state i.e. when go to the AvengersActivity.
                    // By doing that when we click back button from the AvengersActivity we will directly go to phone's home screen because LoginActivity is finished.
    }

    fun savePreferences(title: String) {
        sharedPreferences.edit().putBoolean("isLoggedIn", true).apply()
        sharedPreferences.edit().putString("Title", title).apply()
    }

}