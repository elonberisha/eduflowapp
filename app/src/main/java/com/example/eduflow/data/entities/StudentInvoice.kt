package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela e pagesave të studentëve
@Entity(tableName = "student_invoices")
data class StudentInvoice(
    @PrimaryKey
    val id: Int,
    val publicId: String, // INV-001, INV-002
    val classId: Int, // lidhet me ClassEntity
    val studentId: Int, // lidhet me Student
    val payMonth: String, // 2025-01, 2025-02
    val amount: Double, // shuma totale
    val paidAmount: Double, // sa është paguar
    val status: String // paid, partial, due
)