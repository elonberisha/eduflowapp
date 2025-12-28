package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.ClassProfessor
import com.example.eduflow.data.entities.Professor

@Dao
interface ProfessorDao {

    @Query("SELECT * FROM class_professors WHERE professorId = :professorId")
    suspend fun getByProfessorId(professorId: Int): List<ClassProfessor>

    @Query("SELECT * FROM class_professors WHERE classId = :classId")
    suspend fun getByClassId(classId: Int): List<ClassProfessor>

    @Insert
    suspend fun insert(classProfessor: ClassProfessor)

    @Insert
    suspend fun insertAll(professors: List<Professor>)

    @Query("SELECT * FROM professors WHERE id = :professorId")
    suspend fun getById(professorId: Int): Professor?
}
