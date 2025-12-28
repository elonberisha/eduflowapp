package com.example.eduflow.data.entities

import androidx.room.Entity

// Tabela e lidhjes student - klasë (cili student është në cilën klasë)
@Entity(tableName = "class_students", primaryKeys = ["classId", "studentId"])
data class ClassStudent(
    val classId: Int,
    val studentId: Int,
    val joinDate: String,
    val status: String, // active, left
    val monthlyFee: Double
)