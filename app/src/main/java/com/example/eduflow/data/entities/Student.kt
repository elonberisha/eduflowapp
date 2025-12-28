package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e studentëve - nga databaza jote ekzistuese
@Entity(tableName = "students")
data class Student(
    @PrimaryKey
    val id: Int, // ID nga web databaza
    val publicId: String, // STD-001, STD-002
    val firstName: String,
    val lastName: String,
    val phone: String,
    val email: String?,  // ? = mund të jetë bosh (null)
    val address: String?
)