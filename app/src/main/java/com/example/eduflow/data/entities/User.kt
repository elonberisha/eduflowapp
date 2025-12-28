package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e përdoruesve për login (studentë dhe profesorë)
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val password: String,
    val userType: String, // "student" ose "professor"
    val personId: Int // lidhet me studentId ose professorId
)