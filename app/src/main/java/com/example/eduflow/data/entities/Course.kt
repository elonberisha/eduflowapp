package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e kurseve
@Entity(tableName = "courses")
data class Course(
    @PrimaryKey
    val id: Int,
    val publicId: String, // CRS-001, CRS-002
    val name: String,
    val level: String, // Fillestar, Mesatar, Avancuar
    val price: Double,
    val description: String?
)