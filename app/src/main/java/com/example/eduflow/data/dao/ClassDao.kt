package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.ClassEntity

@Dao
interface ClassDao {

    // Merr klasën me ID
    @Query("SELECT * FROM classes WHERE id = :id")
    suspend fun getById(id: Int): ClassEntity?

    // Merr të gjitha klasat
    @Query("SELECT * FROM classes")
    suspend fun getAll(): List<ClassEntity>

    // Merr klasat e një kursi
    @Query("SELECT * FROM classes WHERE courseId = :courseId")
    suspend fun getByCourseId(courseId: Int): List<ClassEntity>

    // Shton klasë
    @Insert
    suspend fun insert(classEntity: ClassEntity)

    // Shton shumë klasa njëherësh
    @Insert
    suspend fun insertAll(classes: List<ClassEntity>)
}