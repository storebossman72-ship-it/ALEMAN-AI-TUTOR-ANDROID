
package com.example.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningMemoryDao {

    @Query("SELECT * FROM learning_memory ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<LearningMemoryEntity>>

    @Query(
        """
        SELECT * FROM learning_memory
        WHERE nextReviewAt IS NOT NULL
        AND nextReviewAt <= :now
        ORDER BY nextReviewAt ASC
        """
    )
    suspend fun getDueReviews(now: Long): List<LearningMemoryEntity>

    @Query("SELECT * FROM learning_memory WHERE topicKey = :topicKey LIMIT 1")
    suspend fun findByTopic(topicKey: String): LearningMemoryEntity?

    @Upsert
    suspend fun upsert(entry: LearningMemoryEntity)

    @Query("DELETE FROM learning_memory")
    suspend fun clearAll()
}
