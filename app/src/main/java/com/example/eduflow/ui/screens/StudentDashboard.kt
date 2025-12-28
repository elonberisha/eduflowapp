package com.example.eduflow.ui.screens.student

import androidx.compose.ui.platform.LocalContext
import androidx.fragment.app.FragmentActivity
import com.example.eduflow.BiometricHelper
import com.example.eduflow.PreferencesHelper
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eduflow.viewmodel.StudentViewModel
import com.example.eduflow.data.entities.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentDashboard(
    studentId: Int,
    onLogout: () -> Unit,
    onNotificationClick: (List<Int>) -> Unit,
    viewModel: StudentViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }

    LaunchedEffect(studentId) {
        viewModel.loadStudent(studentId)
    }

    val student by viewModel.student.collectAsState()
    val classes by viewModel.classes.collectAsState()
    val courses by viewModel.courses.collectAsState()
    val invoices by viewModel.invoices.collectAsState()
    val exams by viewModel.exams.collectAsState()
    val grades by viewModel.grades.collectAsState()
    val unreadCount by viewModel.unreadNotifications.collectAsState()
    val classIds by viewModel.classIds.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EduFlow") },
                actions = {
                    IconButton(onClick = { onNotificationClick(classIds) }) {
                        BadgedBox(
                            badge = {
                                if (unreadCount > 0) {
                                    Badge { Text(unreadCount.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Notifications, contentDescription = "Njoftimet")
                        }
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Ballina") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                    label = { Text("Orari") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Class, contentDescription = null) },
                    label = { Text("Klasat") }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Default.Grade, contentDescription = null) },
                    label = { Text("Notat") }
                )
                NavigationBarItem(
                    selected = selectedTab == 4,
                    onClick = { selectedTab = 4 },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Profili") }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            val classNames = null
            when (selectedTab) {
                0 -> StudentDashboardTab(student, classes, courses)
                1 -> StudentScheduleTab(classes, exams)
                2 -> StudentClassesTab(classes, courses)
                3 -> StudentGradesTab(grades, exams, classNames = viewModel.classNames.collectAsState().value, professorNames = viewModel.professorNames.collectAsState().value)
                4 -> StudentProfileTab(student)
            }
        }
    }
}

@Composable
fun StudentDashboardTab(student: Student?, classes: List<ClassEntity>, courses: List<Course>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Mire se erdhe,", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = student?.firstName ?: "Student", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SummaryCard(title = "Kurset", value = courses.size.toString(), icon = Icons.Default.Book, modifier = Modifier.weight(1f))
            SummaryCard(title = "Klasat", value = classes.size.toString(), icon = Icons.Default.Class, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun SummaryCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(text = title, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun StudentScheduleTab(classes: List<ClassEntity>, exams: List<Exam>) {
    var selectedSection by remember { mutableStateOf(0) }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ScheduleSectionCard("Ligjeratat", Icons.Default.MenuBook, selectedSection == 0, { selectedSection = 0 }, Modifier.weight(1f))
            ScheduleSectionCard("Provimet", Icons.Default.Quiz, selectedSection == 1, { selectedSection = 1 }, Modifier.weight(1f))
            ScheduleSectionCard("Tjera", Icons.Default.Event, selectedSection == 2, { selectedSection = 2 }, Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        when (selectedSection) {
            0 -> LecturesSection(classes)
            1 -> ExamsSection(exams)
            2 -> OtherSection()
        }
    }
}

@Composable
fun ScheduleSectionCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = icon, contentDescription = null, tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = title, fontSize = 12.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
        }
    }
}

@Composable
fun LecturesSection(classes: List<ClassEntity>) {
    if (classes.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka ligjerata") }
    } else {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(classes) { classEntity -> LectureCard(classEntity) }
        }
    }
}

@Composable
fun LectureCard(classEntity: ClassEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = classEntity.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Niveli: ${classEntity.level}", fontSize = 14.sp)
            Text(text = "Orari: ${parseSchedule(classEntity.schedule)}", fontSize = 14.sp)
        }
    }
}

fun parseSchedule(scheduleJson: String): String {
    return try {
        val days = mutableListOf<String>()
        if (scheduleJson.contains("mon")) days.add("E Hene")
        if (scheduleJson.contains("tue")) days.add("E Marte")
        if (scheduleJson.contains("wed")) days.add("E Merkure")
        if (scheduleJson.contains("thu")) days.add("E Enjte")
        if (scheduleJson.contains("fri")) days.add("E Premte")
        if (scheduleJson.contains("sat")) days.add("E Shtune")
        if (scheduleJson.contains("sun")) days.add("E Diel")
        days.joinToString(", ")
    } catch (e: Exception) { "Pa orar" }
}

@Composable
fun ExamsSection(exams: List<Exam>) {
    if (exams.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka provime") }
    } else {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(exams) { exam -> ExamCard(exam) }
        }
    }
}

@Composable
fun ExamCard(exam: Exam) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = exam.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Data: ${exam.examDate}")
            Text(text = "Ora: ${exam.examTime}")
            exam.location?.let { Text(text = "Vendi: $it") }
        }
    }
}

@Composable
fun OtherSection() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka ngjarje te tjera") }
}

// Tab i Klasave - shfaq klasat dhe kur klikohet shfaq detajet
@Composable
fun StudentClassesTab(classes: List<ClassEntity>, courses: List<Course>) {
    var selectedClass by remember { mutableStateOf<ClassEntity?>(null) }

    if (selectedClass == null) {
        // Lista e klasave
        if (classes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk jeni i regjistruar ne asnje klase") }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(classes) { classEntity ->
                    Card(modifier = Modifier.fillMaxWidth().clickable { selectedClass = classEntity }) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Class, contentDescription = null, modifier = Modifier.size(40.dp), tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(text = classEntity.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(text = "Niveli: ${classEntity.level}", fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    } else {
        // Detajet e klases
        val course = courses.find { it.id == selectedClass!!.courseId }
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            // Butoni mbrapa
            TextButton(onClick = { selectedClass = null }) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Mbrapa")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = selectedClass!!.name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    ClassDetailRow("Kursi", course?.name ?: "Pa kurs")
                    ClassDetailRow("Niveli", selectedClass!!.level)
                    ClassDetailRow("Fillimi", selectedClass!!.startDate)
                    ClassDetailRow("Mbarimi", selectedClass!!.endDate ?: "Pa caktuar")
                    ClassDetailRow("Cmimi mujor", "${selectedClass!!.monthlyPrice} EUR")
                    ClassDetailRow("Orari", parseSchedule(selectedClass!!.schedule))
                }
            }
        }
    }
}

@Composable
fun ClassDetailRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun StudentGradesTab(
    grades: List<Grade>,
    exams: List<Exam>,
    classNames: Map<Int, String>,
    professorNames: Map<Int, String>
) {
    val vleresimGrades = grades.filter { it.gradeType == "vleresim" }
    val provimGrades = grades.filter { it.gradeType == "provim" }

    var selectedSection by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = selectedSection == 0,
                onClick = { selectedSection = 0 },
                label = { Text("Vleresimet (${vleresimGrades.size})") }
            )
            FilterChip(
                selected = selectedSection == 1,
                onClick = { selectedSection = 1 },
                label = { Text("Provimet (${provimGrades.size})") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        val displayGrades = if (selectedSection == 0) vleresimGrades else provimGrades

        if (displayGrades.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(if (selectedSection == 0) "Nuk ka vleresime" else "Nuk ka provime")
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(displayGrades) { grade ->
                    StudentGradeCard(grade, exams, classNames, professorNames)
                }
            }
        }
    }
}
@Composable
fun StudentGradeCard(
    grade: Grade,
    exams: List<Exam>,
    classNames: Map<Int, String>,
    professorNames: Map<Int, String>
) {
    val gradeTitle = when {
        !grade.feedback.isNullOrEmpty() -> grade.feedback
        grade.gradeType == "provim" -> "Provim"
        grade.gradeType == "vleresim" -> "Vleresim"
        else -> "Note"
    }

    val className = classNames[grade.classId] ?: "Pa lende"
    val professorName = professorNames[grade.classId] ?: "Pa profesor"

    val gradeColor = when {
        grade.grade >= 9 -> MaterialTheme.colorScheme.primary
        grade.grade >= 6 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.error
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                // Titulli (komenti)
                Text(text = gradeTitle, fontWeight = FontWeight.Bold, fontSize = 16.sp)

                Spacer(modifier = Modifier.height(4.dp))

                // Emri i lendes
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Book,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = className,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Emri i profesorit
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = professorName,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Piket
                grade.percentage?.let {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Percent, contentDescription = null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "$it%", fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }

                // Data
                Text(text = grade.createdAt, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            // Nota
            Text(
                text = if (grade.grade < 5) "Nuk kaloi" else grade.grade.toInt().toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = gradeColor
            )
        }
    }
}

@Composable
fun StudentProfileTab(student: Student?) {
    val context = LocalContext.current
    val activity = context as? FragmentActivity

    // State per biometric
    var biometricEnabled by remember { mutableStateOf(PreferencesHelper.isBiometricEnabled(context)) }
    val canUseBiometric = remember { BiometricHelper.canAuthenticate(context) }

    if (student == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(100.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${student.firstName} ${student.lastName}",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = student.publicId,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Informacionet personale
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileRow("Telefoni", student.phone)
                    ProfileRow("Email", student.email ?: "Pa email")
                    ProfileRow("Adresa", student.address ?: "Pa adrese")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Biometric settings
            if (canUseBiometric) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Siguria",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Fingerprint,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(text = "Login Biometrik", fontWeight = FontWeight.Medium)
                                    Text(
                                        text = "Fingerprint / Face ID",
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = biometricEnabled,
                                onCheckedChange = { enabled ->
                                    if (enabled && activity != null) {
                                        // Verifiko me biometric para se te aktivizosh
                                        BiometricHelper.authenticate(
                                            activity = activity,
                                            onSuccess = {
                                                PreferencesHelper.setBiometricEnabled(context, true)
                                                biometricEnabled = true
                                                android.widget.Toast.makeText(context, "Biometric u aktivizua!", android.widget.Toast.LENGTH_SHORT).show()
                                            },
                                            onError = { }
                                        )
                                    } else {
                                        PreferencesHelper.setBiometricEnabled(context, false)
                                        biometricEnabled = false
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}