package com.example.trekershagov

import androidx.room.*

@Database(entities = [StepEntry::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun stepDao(): StepDao
}

@Entity(tableName = "steps")
data class StepEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val steps: Int,
    val calories: Float,
    val date: Long
)

@Dao
interface StepDao {
    @Query("SELECT * FROM steps ORDER BY date DESC")
    fun getAll(): List<StepEntry>

    @Insert
    fun insert(step: StepEntry)

    @Query("DELETE FROM steps")
    fun deleteAll()
}