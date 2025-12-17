package com.example.trekershagov

import android.app.Activity
import android.os.Bundle
import java.text.SimpleDateFormat
import  java.util.Locale
import  java.util.Date
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

class ListActivity : Activity() {

    private lateinit var stepsListView: ListView
    private lateinit var deleteButton: Button
private  lateinit var progressTextView: TextView

    private var stepsList: List<StepEntry> = emptyList()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        progressTextView = findViewById(R.id.progress_text)
        stepsListView = findViewById(R.id.steps_list)
        deleteButton = findViewById(R.id.delete_button)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf())
        stepsListView.adapter = adapter

        loadSteps()

        deleteButton.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                val db = Room.databaseBuilder(
                    applicationContext,
                    AppDatabase::class.java,
                    "steps_database"
                ).fallbackToDestructiveMigration().build()
                db.stepDao().deleteAll()

                withContext(Dispatchers.Main) {
                    adapter.clear()
                    adapter.notifyDataSetChanged()
                    progressTextView.text = "Прогресс 0/0 (0%) | Калории: 0/0 (0%)"
                }
            }
        }
    }
fun Long.toFormattedDate(): String
{
    val date = Date(this)
    val formatter =SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault())
    return formatter.format(date)
}
    private fun loadSteps() {
        CoroutineScope(Dispatchers.IO).launch {
            val db = Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java,
                "steps_database"
            ).fallbackToDestructiveMigration().allowMainThreadQueries().build()
            val stepsList = db.stepDao().getAll()

            val calendar = Calendar.getInstance()
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            val todayStart = calendar.timeInMillis

            val todayEntries = stepsList.filter { it.date>=todayStart }
            val todaySteps = todayEntries.sumOf { it.steps }
            val todayCalories = todayEntries.sumOf { it.calories.toDouble() }.toFloat()

            val goals = loadGoals(applicationContext)
            val progressSteps = if (goals.dailyStepsGoal>0)(todaySteps.toFloat()/goals.dailyStepsGoal*100).toInt() else 0
            val progressCalories = if (goals.dailyCaloriesGoal>0)(todayCalories.toFloat()/goals.dailyCaloriesGoal*100).toInt() else 0

            val displayList = stepsList.map { "Шаги: ${it.steps}, Калории: ${it.calories}, Дата: ${it.date.toFormattedDate()}" }

            withContext(Dispatchers.Main) {
                adapter.clear()
                adapter.addAll(displayList)
                adapter.notifyDataSetChanged()

                progressTextView.text = "Шаги ${todaySteps}/${goals.dailyStepsGoal} ${progressSteps}% | Калории: ${todayCalories}/${goals.dailyCaloriesGoal} ${progressCalories}%"
            }
        }
    }



}