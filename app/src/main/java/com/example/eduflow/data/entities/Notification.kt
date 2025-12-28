package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e njoftimeve
@Entity(tableName = "notifications")
data class Notification(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val message: String,
    val fromProfessorId: Int?,
    val toClassId: Int, // per cilen klase (obligative)
    val createdAt: String,
    val isRead: Boolean = false
)