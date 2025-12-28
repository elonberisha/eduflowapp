package com.example.eduflow.data.entities

import androidx.room.Entity

// Tabela e lidhjes profesor - klasë (cili profesor jep mësim në cilën klasë)
@Entity(tableName = "class_professors", primaryKeys = ["classId", "professorId"])
data class ClassProfessor(
    val classId: Int,
    val professorId: Int,
    val payAmount: Double?
)