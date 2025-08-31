package com.example.login

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ValidateActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_validate)

        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Get data from intent
        val username = intent.getStringExtra("USERNAME")
        val password = intent.getStringExtra("PASSWORD")

        // Simple validation
        if (username == "admin" && password == "1234") {
            txtResult.text = "Login Successful! Welcome $username."
        } else {
            txtResult.text = "Login Failed! Invalid username or password."
        }

        // Go back to MainActivity
        btnBack.setOnClickListener {
            finish()
        }
    }
}
