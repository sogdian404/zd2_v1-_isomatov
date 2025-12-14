package com.example.trekershagov

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.gson.Gson

class MainActivity : Activity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        usernameEditText = findViewById(R.id.username)
        passwordEditText = findViewById(R.id.password)
        loginButton = findViewById(R.id.login_button)

        // Check if user is already logged in
        val sharedPref = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val userJson = sharedPref.getString("user_data", null)
        if (userJson != null) {
            startActivity(Intent(this, MenuActivity::class.java))
            finish()
        }

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Поля не должны быть пустыми", Toast.LENGTH_SHORT).show()
            } else {
                // Save user data as JSON in SharedPreferences
                val userData = UserData(username, password)
                val gson = Gson()
                val json = gson.toJson(userData)
                with(sharedPref.edit()) {
                    putString("user_data", json)
                    apply()
                }
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }
    }
}

data class UserData(val username: String, val password: String)