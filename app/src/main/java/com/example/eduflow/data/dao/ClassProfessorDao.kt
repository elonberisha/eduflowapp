package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.ClassProfessor

@Dao
interface ClassProfessorDao {

    // Merr klasat ku jep mësim profesori
    @Query("SELECT * FROM class_professors WHERE professorId = :professorId")
    suspend fun getByProfessorId(professorId: Int): List<ClassProfessor>

    // Merr profesorët e një klase
    @Query("SELECT * FROM class_professors WHERE classId = :classId")
    suspend fun getByClassId(classId: Int): List<ClassProfessor>

    // Shton lidhje profesor-klasë
    @Insert
    suspend fun insert(classProfessor: ClassProfessor)

    // Shton shumë lidhje njëherësh
    @Insert
    suspend fun insertAll(classProfessors: List<ClassProfessor>)
}