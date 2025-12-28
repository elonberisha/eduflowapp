package com.example.eduflow.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.eduflow.data.database.EduFlowDatabase
import com.example.eduflow.data.entities.Notification

class NotificationViewModel(application: Application) : AndroidViewModel(application) {

    private val database = EduFlowDatabase.getDatabase(application)
    private val notificationDao = database.notificationDao()

    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications

    private val _unreadCount = MutableStateFlow(0)
    val unreadCount: StateFlow<Int> = _unreadCount

    suspend fun loadForStudent(classIds: List<Int>) {
        if (classIds.isNotEmpty()) {
            _notifications.value = notificationDao.getForClasses(classIds)
            _unreadCount.value = notificationDao.getUnreadCount(classIds)
        }
    }

    suspend fun loadByProfessor(professorId: Int) {
        _notifications.value = notificationDao.getByProfessor(professorId)
    }

    suspend fun markAsRead(notificationId: Int, classIds: List<Int>) {
        notificationDao.markAsRead(notificationId)
        loadForStudent(classIds)
    }

    suspend fun sendNotification(
        titleText: String,
        messageText: String,
        profId: Int,
        classId: Int
    ) {
        val currentTime = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
        val newNotification = Notification(
            id = 0,
            title = titleText,
            message = messageText,
            fromProfessorId = profId,
            toClassId = classId,
            createdAt = currentTime,
            isRead = false
        )
        notificationDao.insert(newNotification)
        // Ringarko menjehere
        _notifications.value = notificationDao.getByProfessor(profId)
    }
}