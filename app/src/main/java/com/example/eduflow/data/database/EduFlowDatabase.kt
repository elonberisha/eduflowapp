package com.example.eduflow.data.database

// Context - informacion per app-in
import android.content.Context

// Database - annotation qe tregon "kjo eshte databaza kryesore"
import androidx.room.Database

// Room - fabrika qe nderton databazen
import androidx.room.Room

// RoomDatabase - klasa baze qe na jep aftesite e databazes
import androidx.room.RoomDatabase

// Importon te gjitha DAO-t
import com.example.eduflow.data.dao.*

// Importon te gjitha Entity-t
import com.example.eduflow.data.entities.*

// Databaza kryesore e aplikacionit
@Database(
    entities = [
        User::class,
        Student::class,
        Professor::class,
        Course::class,
        ClassEntity::class,
        StudentInvoice::class,
        ClassStudent::class,
        ClassProfessor::class,
        Notification::class,
        Exam::class,
        Grade::class
    ],
    version = 5 // rrisim versionin sepse shtuam tabela te reja
)
abstract class EduFlowDatabase : RoomDatabase() {

    // DAO-t qe mund te perdorim
    abstract fun userDao(): UserDao
    abstract fun studentDao(): StudentDao
    abstract fun professorDao(): ProfessorDao
    abstract fun courseDao(): CourseDao
    abstract fun classDao(): ClassDao
    abstract fun studentInvoiceDao(): StudentInvoiceDao
    abstract fun classStudentDao(): ClassStudentDao
    abstract fun classProfessorDao(): ClassProfessorDao
    abstract fun notificationDao(): NotificationDao
    abstract fun examDao(): ExamDao
    abstract fun gradeDao(): GradeDao

    // Singleton - vetem nje instance e databazes
    companion object {
        @Volatile
        private var INSTANCE: EduFlowDatabase? = null

        fun getDatabase(context: Context): EduFlowDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EduFlowDatabase::class.java,
                    "eduflow_database"
                )
                    .fallbackToDestructiveMigration() // nese ndryshon struktura, rikrijoje databazen
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}