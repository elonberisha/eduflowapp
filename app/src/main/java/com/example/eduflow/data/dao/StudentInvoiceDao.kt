package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.StudentInvoice

@Dao
interface StudentInvoiceDao {

    // Merr pagesat e një studenti
    @Query("SELECT * FROM student_invoices WHERE studentId = :studentId")
    suspend fun getByStudentId(studentId: Int): List<StudentInvoice>

    // Merr të gjitha pagesat
    @Query("SELECT * FROM student_invoices")
    suspend fun getAll(): List<StudentInvoice>

    // Shton pagesë
    @Insert
    suspend fun insert(invoice: StudentInvoice)

    // Shton shumë pagesa njëherësh
    @Insert
    suspend fun insertAll(invoices: List<StudentInvoice>)
}