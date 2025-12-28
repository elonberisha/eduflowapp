package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.ClassStudent

@Dao
interface ClassStudentDao {

    // Merr klasat ku është studenti
    @Query("SELECT * FROM class_students WHERE studentId = :studentId")
    suspend fun getByStudentId(studentId: Int): List<ClassStudent>

    // Merr studentët e një klase
    @Query("SELECT * FROM class_students WHERE classId = :classId")
    suspend fun getByClassId(classId: Int): List<ClassStudent>

    // Shton lidhje student-klasë
    @Insert
    suspend fun insert(classStudent: ClassStudent)

    // Shton shumë lidhje njëherësh
    @Insert
    suspend fun insertAll(classStudents: List<ClassStudent>)
}