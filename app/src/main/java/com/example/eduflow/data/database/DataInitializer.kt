package com.example.eduflow.data.database

import android.content.Context

// Fut te dhenat demo ne databaze kur hapet app-i
object DataInitializer {

    suspend fun initialize(context: Context) {
        val database = EduFlowDatabase.getDatabase(context)

        // Kontrollo nese ka te dhena
        val users = database.userDao().getAll()

        // Nese databaza eshte bosh, fut te dhenat demo
        if (users.isEmpty()) {
            // Fut studentet
            database.studentDao().insertAll(DemoData.students)

            // Fut profesoret
            database.professorDao().insertAll(DemoData.professors)

            // Fut kurset
            database.courseDao().insertAll(DemoData.courses)

            // Fut klasat
            database.classDao().insertAll(DemoData.classes)

            // Fut lidhjet student-klase
            database.classStudentDao().insertAll(DemoData.classStudents)

            // Fut lidhjet profesor-klase
            database.classProfessorDao().insertAll(DemoData.classProfessors)

            // Fut pagesat
            database.studentInvoiceDao().insertAll(DemoData.invoices)

            // Fut users per login
            DemoData.users.forEach { database.userDao().insert(it) }

            // Fut njoftimet
            database.notificationDao().insertAll(DemoData.notifications)

            // Fut provimet
            database.examDao().insertAll(DemoData.exams)

            // Fut notat
            database.gradeDao().insertAll(DemoData.grades)
        }
    }
}