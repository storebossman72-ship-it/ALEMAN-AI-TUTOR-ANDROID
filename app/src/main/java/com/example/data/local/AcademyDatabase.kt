package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "notebook_entries")
data class NotebookEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val germanPhrase: String,
    val spanishMeaning: String,
    val phoneticGuide: String,
    val personalNote: String,
    val category: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "phase_completions")
data class PhaseCompletionEntity(
    @PrimaryKey val phaseName: String,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "exercise_results")
data class ExerciseResultEntity(
    @PrimaryKey val exerciseId: String,
    val competencyName: String,
    val mastered: Boolean,
    val neededAlternative: Boolean,
    val updatedAt: Long = System.currentTimeMillis()
)

@Dao
interface NotebookDao {
    @Query("SELECT * FROM notebook_entries ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<NotebookEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: NotebookEntryEntity): Long

    @Query("DELETE FROM notebook_entries WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT COUNT(*) FROM notebook_entries")
    suspend fun count(): Int
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM phase_completions")
    fun observeCompletedPhases(): Flow<List<PhaseCompletionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markPhaseCompleted(phase: PhaseCompletionEntity)

    @Query("SELECT * FROM exercise_results")
    fun observeExerciseResults(): Flow<List<ExerciseResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertExerciseResult(result: ExerciseResultEntity)

    @Query("DELETE FROM phase_completions")
    suspend fun clearPhases()

    @Query("DELETE FROM exercise_results")
    suspend fun clearExercises()
}

@Database(
    entities = [
        NotebookEntryEntity::class,
        PhaseCompletionEntity::class,
        ExerciseResultEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AcademyDatabase : RoomDatabase() {
    abstract fun notebookDao(): NotebookDao
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var INSTANCE: AcademyDatabase? = null

        fun getInstance(context: Context): AcademyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AcademyDatabase::class.java,
                    "aleman_ai_tutor.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
