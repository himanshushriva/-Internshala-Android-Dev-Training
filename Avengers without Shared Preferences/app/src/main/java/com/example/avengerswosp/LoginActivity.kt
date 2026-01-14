package com.example.avengerswosp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class LoginActivity : AppCompatActivity() , View.OnClickListener {

    lateinit var etMobileNumber: EditText
    lateinit var etPassword: EditText
    lateinit var btnLogin: Button
    lateinit var txtForgotPassword: TextView
    lateinit var txtRegister: TextView
    val validMobileNumber = "9876543210"
    val validPassword = arrayOf("tony", "steve", "bruce", "thanos")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        title = "Login"

        etMobileNumber = findViewById(R.id.etMobileNumber)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        txtForgotPassword = findViewById(R.id.txtForgotPassword)
        txtRegister = findViewById(R.id.txtRegister)

        var isLoggedIn = false // R.bool.isLoggedIn

        if (isLoggedIn) {
            val intent = Intent(this, AvengersActivity::class.java)
            startActivity(intent)
            finish()
        }

// Method 1 to implement OnClickListener on a button
        btnLogin.setOnClickListener {

            val mobileNumber = etMobileNumber.text.toString()
            val password = etPassword.text.toString()
            val nameOfAvenger: String

            val intent = Intent(this@LoginActivity, AvengersActivity::class.java)

            /*if (mobileNumber == validMobileNumber && validPassword.contains(password)) {
                isLoggedIn = true
            }*/

            if (mobileNumber == validMobileNumber) {
                if (password == validPassword[0]) {
                    nameOfAvenger = "Iron Man"
                    intent.putExtra("Name", nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[1]) {
                    nameOfAvenger = "Captain America"
                    intent.putExtra("Name", nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[2]) {
                    nameOfAvenger = "The Hulk"
                    intent.putExtra("Name", nameOfAvenger)
                    startActivity(intent)
                }
                else if (password == validPassword[3]) {
                    nameOfAvenger = "The Avenger"
                    intent.putExtra("Name", nameOfAvenger)
                    startActivity(intent)
                }
                else Toast.makeText(this@LoginActivity, "Incorrect Credentials", Toast.LENGTH_SHORT).show()
            }
            else Toast.makeText(this@LoginActivity, "Incorrect Credentials", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onPause() {
        super.onPause()
        finish()
    }

// Method 2 to implement OnClickListener on a button
    // btnLogin.set
    override fun onClick(p0: View?) {
        Toast.makeText(this, "Login Clicked", Toast.LENGTH_LONG).show()
    }

}