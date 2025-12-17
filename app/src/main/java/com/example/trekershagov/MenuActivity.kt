package com.example.trekershagov

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton

class MenuActivity : Activity() {

    private lateinit var inputButton: ImageButton
    private lateinit var listButton: ImageButton
    private lateinit var settingsButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        inputButton = findViewById(R.id.input_icon)
        listButton = findViewById(R.id.list_icon)
        settingsButton = findViewById(R.id.settings_icon)

        inputButton.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }

        listButton.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }

        settingsButton.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}