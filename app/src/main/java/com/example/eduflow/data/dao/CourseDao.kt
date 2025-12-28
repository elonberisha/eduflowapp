package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.Course

@Dao
interface CourseDao {

    // Merr kursin me ID
    @Query("SELECT * FROM courses WHERE id = :id")
    suspend fun getById(id: Int): Course?

    // Merr të gjithë kurset
    @Query("SELECT * FROM courses")
    suspend fun getAll(): List<Course>

    // Shton kurs
    @Insert
    suspend fun insert(course: Course)

    // Shton shumë kurse njëherësh
    @Insert
    suspend fun insertAll(courses: List<Course>)
}