package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.Exam

// DAO per operacione me tabelen exams
@Dao
interface ExamDao {

    // Merr provimet per nje klase
    @Query("SELECT * FROM exams WHERE classId = :classId ORDER BY examDate ASC")
    suspend fun getByClassId(classId: Int): List<Exam>

    // Merr te gjitha provimet
    @Query("SELECT * FROM exams ORDER BY examDate ASC")
    suspend fun getAll(): List<Exam>

    // Merr provimin me ID
    @Query("SELECT * FROM exams WHERE id = :id")
    suspend fun getById(id: Int): Exam?

    // Shton provim
    @Insert
    suspend fun insert(exam: Exam)

    // Shton shume provime njeheresh
    @Insert
    suspend fun insertAll(exams: List<Exam>)
}