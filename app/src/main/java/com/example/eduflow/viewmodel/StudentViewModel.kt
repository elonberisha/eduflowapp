package com.example.eduflow.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.eduflow.data.database.EduFlowDatabase
import com.example.eduflow.data.entities.*

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val database = EduFlowDatabase.getDatabase(application)
    private val studentDao = database.studentDao()
    private val classStudentDao = database.classStudentDao()
    private val classDao = database.classDao()
    private val courseDao = database.courseDao()
    private val invoiceDao = database.studentInvoiceDao()
    private val examDao = database.examDao()
    private val gradeDao = database.gradeDao()
    private val notificationDao = database.notificationDao()
    private val professorDao = database.professorDao()
    private val classProfessorDao = database.classProfessorDao()

    private val _student = MutableStateFlow<Student?>(null)
    val student: StateFlow<Student?> = _student

    private val _classes = MutableStateFlow<List<ClassEntity>>(emptyList())
    val classes: StateFlow<List<ClassEntity>> = _classes

    private val _courses = MutableStateFlow<List<Course>>(emptyList())
    val courses: StateFlow<List<Course>> = _courses

    private val _invoices = MutableStateFlow<List<StudentInvoice>>(emptyList())
    val invoices: StateFlow<List<StudentInvoice>> = _invoices

    private val _exams = MutableStateFlow<List<Exam>>(emptyList())
    val exams: StateFlow<List<Exam>> = _exams

    private val _grades = MutableStateFlow<List<Grade>>(emptyList())
    val grades: StateFlow<List<Grade>> = _grades

    private val _unreadNotifications = MutableStateFlow(0)
    val unreadNotifications: StateFlow<Int> = _unreadNotifications

    private val _classIds = MutableStateFlow<List<Int>>(emptyList())
    val classIds: StateFlow<List<Int>> = _classIds

    // Map per emrin e klases sipas classId
    private val _classNames = MutableStateFlow<Map<Int, String>>(emptyMap())
    val classNames: StateFlow<Map<Int, String>> = _classNames

    // Map per emrin e profesorit sipas classId
    private val _professorNames = MutableStateFlow<Map<Int, String>>(emptyMap())
    val professorNames: StateFlow<Map<Int, String>> = _professorNames

    suspend fun loadStudent(studentId: Int) {
        _student.value = studentDao.getById(studentId)

        val classStudents = classStudentDao.getByStudentId(studentId)
        val classIdList = classStudents.map { it.classId }
        _classIds.value = classIdList

        val classList = mutableListOf<ClassEntity>()
        val classNamesMap = mutableMapOf<Int, String>()
        val professorNamesMap = mutableMapOf<Int, String>()

        for (classId in classIdList) {
            classDao.getById(classId)?.let { classEntity ->
                classList.add(classEntity)
                classNamesMap[classId] = classEntity.name

                // Merr profesorin e klases
                val classProfessors = classProfessorDao.getByClassId(classId)
                if (classProfessors.isNotEmpty()) {
                    val professor = professorDao.getById(classProfessors[0].professorId)
                    professor?.let {
                        professorNamesMap[classId] = "${it.firstName} ${it.lastName}"
                    }
                }
            }
        }
        _classes.value = classList
        _classNames.value = classNamesMap
        _professorNames.value = professorNamesMap

        val courseIds = classList.map { it.courseId }.distinct()
        val courseList = mutableListOf<Course>()
        for (courseId in courseIds) {
            courseDao.getById(courseId)?.let { courseList.add(it) }
        }
        _courses.value = courseList

        _invoices.value = invoiceDao.getByStudentId(studentId)

        val examList = mutableListOf<Exam>()
        for (classId in classIdList) {
            examList.addAll(examDao.getByClassId(classId))
        }
        _exams.value = examList

        _grades.value = gradeDao.getByStudentId(studentId)

        if (classIdList.isNotEmpty()) {
            _unreadNotifications.value = notificationDao.getUnreadCount(classIdList)
        }
    }
}