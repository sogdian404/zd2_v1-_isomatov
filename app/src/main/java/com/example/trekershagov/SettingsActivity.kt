package com.example.trekershagov

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class SettingsActivity : Activity() {

    private lateinit var goalEditText: EditText
    private lateinit var saveGoalButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        goalEditText = findViewById(R.id.goal_input)
        saveGoalButton = findViewById(R.id.save_goal_button)


        val goals = loadGoals(this)
        goalEditText.setText(goals.dailyStepsGoal.toString())

        saveGoalButton.setOnClickListener {
            val goalStr = goalEditText.text.toString()
            if (goalStr.isEmpty()) {
                Toast.makeText(this, "Введите цель по шагам", Toast.LENGTH_SHORT).show()
            } else {
                val goal = goalStr.toInt()
                val newGoals = Goals(goal)
                saveGoals(this, newGoals)
                Toast.makeText(this, "Цель сохранена", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }
    }
}
