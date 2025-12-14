package com.example.trekershagov

import android.app.Activity
import android.os.Bundle
import java.text.SimpleDateFormat
import  java.util.Locale
import  java.util.Date
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ListActivity : Activity() {

    private lateinit var stepsListView: ListView
    private lateinit var deleteButton: Button

    private var stepsList: List<StepEntry> = emptyList()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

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
                ).build()
                db.stepDao().deleteAll()

                withContext(Dispatchers.Main) {
                    adapter.clear()
                    adapter.notifyDataSetChanged()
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
            ).allowMainThreadQueries().build()
            val stepsList = db.stepDao().getAll()

            val displayList = stepsList.map { "Шаги: ${it.steps}, Дата: ${it.date.toFormattedDate()}" }

            withContext(Dispatchers.Main) {
                adapter.clear()
                adapter.addAll(displayList)
                adapter.notifyDataSetChanged()
            }
        }
    }



}