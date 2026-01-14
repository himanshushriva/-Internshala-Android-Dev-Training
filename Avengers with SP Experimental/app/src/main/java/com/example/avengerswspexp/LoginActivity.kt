package com.example.avengerswspexp

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class LoginActivity : AppCompatActivity() {

    lateinit var btnLogin: Button
    lateinit var etMobileNumber: EditText
    lateinit var etPassword: EditText
    val validMobileNumber = "9876543210"
    val validPassword = arrayOf("tony", "steve", "bruce", "thanos")

    lateinit var sharedPreference: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new)

        sharedPreference = getSharedPreferences("Avenger", MODE_PRIVATE)
        // Shared Preferences ka use kiye bina ek variable(ya String.xml me) me true or false store
        // karke dekhna ki Shared Preferences ka feature achieve kiya ja sakta hai ya nahi.

        val isLoggedIn = sharedPreference.getBoolean("isLoggedIn", false)

        if (isLoggedIn) {
            val intent = Intent(this, AvengersActivity::class.java)
            startActivity(intent)
            finish()
        } else setContentView(R.layout.activity_new)

        title = "Login"

        btnLogin = findViewById(R.id.btnLogin)
        etMobileNumber = findViewById(R.id.etPhone)
        etPassword = findViewById(R.id.etPassword)

        btnLogin.setOnClickListener {
            val mobileNumber = etMobileNumber.text.toString()
            val password = etPassword.text.toString()
            var nameOfAvenger: String

            val intent = Intent(this@LoginActivity, AvengersActivity::class.java)

            if (mobileNumber == validMobileNumber) {
                if (password == validPassword[0]) {
                    nameOfAvenger = "Iron Man"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[1]) {
                    nameOfAvenger = "Captain America"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[2]) {
                    nameOfAvenger = "The Hulk"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[3]) {
                    nameOfAvenger = "The Avenger"
                    savePreferences(nameOfAvenger)
                    startActivity(intent)
                }
                else Toast.makeText(this@LoginActivity, "Incorrect Credentials", Toast.LENGTH_SHORT).show()
            }
            // else Toast.makeText(this@LoginActivity, "Incorrect Credentials", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onPause() {
        super.onPause()
        finish()
    }

    fun savePreferences(title: String) {
        sharedPreference.edit().putBoolean("isLoggedIn", true).apply()
        sharedPreference.edit().putString("Title", title).apply()
    }

}