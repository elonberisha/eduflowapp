package com.example.eduflow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.eduflow.data.entities.Notification

@Dao
interface NotificationDao {

    @Query("SELECT * FROM notifications WHERE toClassId IN (:classIds) ORDER BY createdAt DESC")
    suspend fun getForClasses(classIds: List<Int>): List<Notification>

    @Query("SELECT * FROM notifications WHERE fromProfessorId = :professorId ORDER BY createdAt DESC")
    suspend fun getByProfessor(professorId: Int): List<Notification>

    @Insert
    suspend fun insert(notification: Notification)

    @Insert
    suspend fun insertAll(notifications: List<Notification>)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
    suspend fun markAsRead(id: Int)

    @Query("SELECT COUNT(*) FROM notifications WHERE toClassId IN (:classIds) AND isRead = 0")
    suspend fun getUnreadCount(classIds: List<Int>): Int
}