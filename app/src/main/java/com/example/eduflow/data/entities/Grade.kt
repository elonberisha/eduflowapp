package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grades")
data class Grade(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val studentId: Int,
    val classId: Int,
    val examId: Int?,
    val grade: Double, // nota 6-10 ose 4 per nuk kaloi
    val percentage: Int?, // piket ne % (1-100)
    val gradeType: String, // "vleresim" ose "provim"
    val feedback: String?,
    val createdAt: String
)