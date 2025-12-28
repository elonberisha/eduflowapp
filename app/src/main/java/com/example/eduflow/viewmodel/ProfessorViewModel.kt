package com.example.eduflow.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.eduflow.data.database.EduFlowDatabase
import com.example.eduflow.data.entities.*

class ProfessorViewModel(application: Application) : AndroidViewModel(application) {

    private val database = EduFlowDatabase.getDatabase(application)
    private val professorDao = database.professorDao()
    private val classProfessorDao = database.classProfessorDao()
    private val classDao = database.classDao()
    private val classStudentDao = database.classStudentDao()
    private val studentDao = database.studentDao()
    private val examDao = database.examDao()
    private val gradeDao = database.gradeDao()

    private val _professor = MutableStateFlow<Professor?>(null)
    val professor: StateFlow<Professor?> = _professor

    private val _classes = MutableStateFlow<List<ClassEntity>>(emptyList())
    val classes: StateFlow<List<ClassEntity>> = _classes

    private val _students = MutableStateFlow<List<Student>>(emptyList())
    val students: StateFlow<List<Student>> = _students

    private val _exams = MutableStateFlow<List<Exam>>(emptyList())
    val exams: StateFlow<List<Exam>> = _exams

    private val _grades = MutableStateFlow<List<Grade>>(emptyList())
    val grades: StateFlow<List<Grade>> = _grades

    private val _studentsInClass = MutableStateFlow<List<Student>>(emptyList())
    val studentsInClass: StateFlow<List<Student>> = _studentsInClass

    private var currentProfessorId: Int = 0

    suspend fun loadProfessor(professorId: Int) {
        currentProfessorId = professorId
        _professor.value = professorDao.getById(professorId)

        val classProfessors = classProfessorDao.getByProfessorId(professorId)
        val classIds = classProfessors.map { it.classId }

        val classList = mutableListOf<ClassEntity>()
        for (classId in classIds) {
            classDao.getById(classId)?.let { classList.add(it) }
        }
        _classes.value = classList

        val studentList = mutableListOf<Student>()
        for (classId in classIds) {
            val classStudents = classStudentDao.getByClassId(classId)
            for (cs in classStudents) {
                studentDao.getById(cs.studentId)?.let { student ->
                    if (studentList.none { it.id == student.id }) {
                        studentList.add(student)
                    }
                }
            }
        }
        _students.value = studentList

        val examList = mutableListOf<Exam>()
        for (classId in classIds) {
            examList.addAll(examDao.getByClassId(classId))
        }
        _exams.value = examList

        val gradeList = mutableListOf<Grade>()
        for (classId in classIds) {
            gradeList.addAll(gradeDao.getByClassId(classId))
        }
        _grades.value = gradeList
    }

    suspend fun loadStudentsInClass(classId: Int) {
        val classStudents = classStudentDao.getByClassId(classId)
        val studentList = mutableListOf<Student>()
        for (cs in classStudents) {
            studentDao.getById(cs.studentId)?.let { studentList.add(it) }
        }
        _studentsInClass.value = studentList
    }

    suspend fun addGrade(
        studentId: Int,
        classId: Int,
        gradeValue: Double,
        percentage: Int?,
        gradeType: String,
        feedback: String?
    ) {
        val currentDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        val grade = Grade(
            id = 0,
            studentId = studentId,
            classId = classId,
            examId = null,
            grade = gradeValue,
            percentage = percentage,
            gradeType = gradeType,
            feedback = feedback,
            createdAt = currentDate
        )
        gradeDao.insert(grade)
        loadProfessor(currentProfessorId)
    }
}