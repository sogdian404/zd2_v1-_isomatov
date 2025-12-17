package com.example.trekershagov


import com.google.gson.Gson
import android.content.Context

data class Goals(val dailyStepsGoal: Int = 10000) {
    val dailyCaloriesGoal: Float
        get() = dailyStepsGoal * 0.04f
}

// Функции для сохранения/загрузки (можно вызвать из Settings)
fun saveGoals(context: Context, goals: Goals) {
    val sharedPref = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    val gson = Gson()
    val json = gson.toJson(goals)
    sharedPref.edit().putString("goals_data", json).apply()
}

fun loadGoals(context: Context): Goals {
    val sharedPref = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    val json = sharedPref.getString("goals_data", null)
    return if (json != null) {
        Gson().fromJson(json, Goals::class.java)
    } else {
        Goals()
    }
}