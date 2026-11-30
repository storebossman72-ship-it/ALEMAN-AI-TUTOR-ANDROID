
package com.example.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "learning_memory",
    indices = [
        Index(value = ["topicKey"], unique = true),
        Index(value = ["nextReviewAt"])
    ]
)
data class LearningMemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val topicKey: String,
    val topicLabel: String,
    val competencyName: String,
    val observation: String,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val mastery: Float = 0f,
    val nextReviewAt: Long? = null,
    val updatedAt: Long = System.currentTimeMillis()
)
