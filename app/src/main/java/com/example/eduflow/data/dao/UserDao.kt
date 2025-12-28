package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.User
//(Data Access Object)
// DAO për operacione me tabelën users
@Dao //Annotation
interface UserDao {

    // Kërkon user me email dhe password (për login)
    @Query("SELECT * FROM users WHERE email = :email AND password = :password")
    suspend fun login(email: String, password: String): User?

    // Shton user të ri
    @Insert
    suspend fun insert(user: User)

    // Merr të gjithë users
    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>
}
