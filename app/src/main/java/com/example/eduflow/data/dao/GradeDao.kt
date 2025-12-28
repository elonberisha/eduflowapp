package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.eduflow.data.entities.Grade

@Dao
interface GradeDao {

    @Query("SELECT * FROM grades WHERE studentId = :studentId ORDER BY createdAt DESC")
    suspend fun getByStudentId(studentId: Int): List<Grade>

    @Query("SELECT * FROM grades WHERE classId = :classId ORDER BY createdAt DESC")
    suspend fun getByClassId(classId: Int): List<Grade>

    @Query("SELECT * FROM grades WHERE studentId = :studentId AND examId = :examId")
    suspend fun getByStudentAndExam(studentId: Int, examId: Int): Grade?

    @Insert
    suspend fun insert(grade: Grade)

    @Insert
    suspend fun insertAll(grades: List<Grade>)

    @Update
    suspend fun update(grade: Grade)
}