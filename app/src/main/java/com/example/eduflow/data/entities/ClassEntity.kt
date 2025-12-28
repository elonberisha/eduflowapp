package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e klasave (nuk e quajmë Class sepse është fjalë e rezervuar në Kotlin)
@Entity(tableName = "classes")
data class ClassEntity(
    @PrimaryKey
    val id: Int,
    val publicId: String, // CLS-001, CLS-002
    val courseId: Int, // lidhet me Course
    val name: String,
    val level: String,
    val startDate: String,
    val endDate: String?,
    val schedule: String, // JSON i orarit
    val monthlyPrice: Double
)