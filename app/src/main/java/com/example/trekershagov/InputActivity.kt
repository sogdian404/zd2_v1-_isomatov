package com.example.trekershagov
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class InputActivity : Activity() {

    private lateinit var stepsEditText: EditText
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        stepsEditText = findViewById(R.id.steps_input)
        saveButton = findViewById(R.id.save_button)

        saveButton.setOnClickListener {
            val stepsStr = stepsEditText.text.toString()
            if (stepsStr.isEmpty()) {
                Toast.makeText(this, "Введите количество шагов", Toast.LENGTH_SHORT).show()
            } else {
                val steps = stepsStr.toInt()
                val cal = steps * 0.04f
                val stepEntry = StepEntry(steps = steps, calories = cal, date = System.currentTimeMillis())

                CoroutineScope(Dispatchers.IO).launch {
                    val db = Room.databaseBuilder(
                        applicationContext,
                        AppDatabase::class.java,
                        "steps_database"
                    ).fallbackToDestructiveMigration().allowMainThreadQueries().build()
                    db.stepDao().insert(stepEntry)
                }

                Toast.makeText(this, "Шаги сохранены", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }
    }
}
