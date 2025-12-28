package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e provimeve
@Entity(tableName = "exams")
data class Exam(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val classId: Int, // per cilen klase
    val title: String, // emri i provimit (Provimi Final, Testi 1, etj)
    val examDate: String, // data e provimit
    val examTime: String, // ora e provimit
    val location: String? // vendi (salla)
)