package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.Student
//(Data Access Object)
@Dao
interface StudentDao {

    // Merr studentin me ID
    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getById(id: Int): Student?

    // Merr të gjithë studentët
    @Query("SELECT * FROM students")
    suspend fun getAll(): List<Student>

    // Shton student
    @Insert
    suspend fun insert(student: Student)

    // Shton shumë studentë njëherësh
    @Insert
    suspend fun insertAll(students: List<Student>)
}