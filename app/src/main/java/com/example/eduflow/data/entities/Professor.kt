package com.example.eduflow.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "professors")
data class Professor(
    @PrimaryKey
    val id: Int,
    val publicId: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val address: String?,
    val education: String?,
    val biography: String?
)