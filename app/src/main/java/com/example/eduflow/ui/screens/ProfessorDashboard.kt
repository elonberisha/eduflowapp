package com.example.eduflow.ui.screens.professor


import androidx.compose.ui.platform.LocalContext
import androidx.fragment.app.FragmentActivity
import com.example.eduflow.BiometricHelper
import com.example.eduflow.PreferencesHelper
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import com.example.eduflow.viewmodel.ProfessorViewModel
import com.example.eduflow.data.entities.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessorDashboard(
    professorId: Int,
    onLogout: () -> Unit,
    onNotificationClick: (List<ClassEntity>) -> Unit,
    viewModel: ProfessorViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(professorId) {
        viewModel.loadProfessor(professorId)
    }

    val professor by viewModel.professor.collectAsState()
    val classes by viewModel.classes.collectAsState()
    val students by viewModel.students.collectAsState()
    val exams by viewModel.exams.collectAsState()
    val grades by viewModel.grades.collectAsState()
    val studentsInClass by viewModel.studentsInClass.collectAsState()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EduFlow") },
                actions = {
                    IconButton(onClick = { onNotificationClick(classes) }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Njoftimet")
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
            when (selectedTab) {
                0 -> ProfDashboardTab(professor, classes, students)
                1 -> ProfScheduleTab(classes, exams)
                2 -> ProfClassesTab(classes, viewModel, coroutineScope, studentsInClass)
                3 -> ProfGradesTab(grades, students, classes, viewModel, coroutineScope, studentsInClass)
                4 -> ProfProfileTab(professor)
            }
        }
    }
}

@Composable
fun ProfDashboardTab(professor: Professor?, classes: List<ClassEntity>, students: List<Student>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Mire se erdhe,", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = professor?.firstName ?: "Profesor", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ProfSummaryCard("Klasat", classes.size.toString(), Icons.Default.Class, Modifier.weight(1f))
            ProfSummaryCard("Studentet", students.size.toString(), Icons.Default.People, Modifier.weight(1f))


        }

    }
}

@Composable
fun ProfSummaryCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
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
fun ProfScheduleTab(classes: List<ClassEntity>, exams: List<Exam>) {
    var selectedSection by remember { mutableStateOf(0) }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ProfScheduleCard("Ligjeratat", Icons.Default.MenuBook, selectedSection == 0, { selectedSection = 0 }, Modifier.weight(1f))
            ProfScheduleCard("Provimet", Icons.Default.Quiz, selectedSection == 1, { selectedSection = 1 }, Modifier.weight(1f))
            ProfScheduleCard("Tjera", Icons.Default.Event, selectedSection == 2, { selectedSection = 2 }, Modifier.weight(1f))

        }
        Spacer(modifier = Modifier.height(16.dp))
        when (selectedSection) {
            0 -> ProfLecturesSection(classes)
            1 -> ProfExamsSection(exams)
            2 -> ProfOtherSection()
        }
    }
}

@Composable
fun ProfScheduleCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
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
fun ProfLecturesSection(classes: List<ClassEntity>) {
    if (classes.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka ligjerata") }
    } else {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(classes) { classEntity ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = classEntity.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(text = "Orari: ${parseScheduleProf(classEntity.schedule)}", fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

fun parseScheduleProf(scheduleJson: String): String {
    return try {
        val days = mutableListOf<String>()
        if (scheduleJson.contains("mon")) days.add("E Hene")
        if (scheduleJson.contains("tue")) days.add("E Marte")
        if (scheduleJson.contains("wed")) days.add("E Merkure")
        if (scheduleJson.contains("thu")) days.add("E Enjte")
        if (scheduleJson.contains("fri")) days.add("E Premte")
        days.joinToString(", ")
    } catch (e: Exception) { "Pa orar" }
}

@Composable
fun ProfExamsSection(exams: List<Exam>) {
    if (exams.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka provime") }
    } else {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(exams) { exam ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = exam.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(text = "Data: ${exam.examDate} - Ora: ${exam.examTime}")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfOtherSection() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk ka ngjarje te tjera") }
}

@Composable
fun ProfClassesTab(
    classes: List<ClassEntity>,
    viewModel: ProfessorViewModel,
    coroutineScope: kotlinx.coroutines.CoroutineScope,
    studentsInClass: List<Student>
) {
    var selectedClass by remember { mutableStateOf<ClassEntity?>(null) }


    if (selectedClass == null) {
        if (classes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Nuk keni klasa") }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(classes) { classEntity ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable {
                            selectedClass = classEntity
                            coroutineScope.launch { viewModel.loadStudentsInClass(classEntity.id) }
                        }
                    ) {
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
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            TextButton(onClick = { selectedClass = null }) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Mbrapa")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = selectedClass!!.name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Niveli: ${selectedClass!!.level}")
                    Text(text = "Fillimi: ${selectedClass!!.startDate}")
                    Text(text = "Mbarimi: ${selectedClass!!.endDate ?: "Pa caktuar"}")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Studentet (${studentsInClass.size})", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(studentsInClass) { student ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(text = "${student.firstName} ${student.lastName}", fontWeight = FontWeight.Medium)
                                Text(text = "${student.publicId} | ${student.email ?: "Pa email"}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfGradesTab(
    grades: List<Grade>,
    students: List<Student>,
    classes: List<ClassEntity>,
    viewModel: ProfessorViewModel,
    coroutineScope: kotlinx.coroutines.CoroutineScope,
    studentsInClass: List<Student>
) {

    var showDialog by remember { mutableStateOf(false) }
    var selectedClassId by remember { mutableStateOf<Int?>(null) }
    var selectedStudentId by remember { mutableStateOf<Int?>(null) }
    var selectedGrade by remember { mutableStateOf<Int?>(null) }
    var selectedGradeType by remember { mutableStateOf<String?>(null) }
    var percentageText by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf("") }

    // Ndaj notat sipas llojit
    val vleresimGrades = grades.filter { it.gradeType == "vleresim" }
    val provimGrades = grades.filter { it.gradeType == "provim" }

    var selectedSection by remember { mutableStateOf(0) }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Shto Note")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tabs per Vleresime dhe Provime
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
                    val studentName = students.find { it.id == grade.studentId }?.let { "${it.firstName} ${it.lastName}" } ?: "?"
                    val gradeColor = when {
                        grade.grade >= 9 -> MaterialTheme.colorScheme.primary
                        grade.grade >= 6 -> MaterialTheme.colorScheme.tertiary
                        else -> MaterialTheme.colorScheme.error
                    }
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = studentName, fontWeight = FontWeight.Bold)
                                grade.feedback?.let { Text(text = it, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                                grade.percentage?.let {
                                    Text(text = "$it%", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Text(
                                text = if (grade.grade < 5) "Nuk kaloi" else grade.grade.toInt().toString(),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = gradeColor
                            )
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Shto Note") },
            text = {
                Column {
                    // Dropdown Lloji i notes
                    var expandedType by remember { mutableStateOf(false) }
                    val typeOptions = listOf("vleresim" to "Vleresim", "provim" to "Provim")
                    OutlinedTextField(
                        value = typeOptions.find { it.first == selectedGradeType }?.second ?: "Zgjidh llojin",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Lloji") },
                        trailingIcon = { IconButton(onClick = { expandedType = true }) { Icon(Icons.Default.ArrowDropDown, null) } },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(expanded = expandedType, onDismissRequest = { expandedType = false }) {
                        typeOptions.forEach { (value, label) ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = { selectedGradeType = value; expandedType = false }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Dropdown Klasa
                    var expandedClass by remember { mutableStateOf(false) }
                    OutlinedTextField(
                        value = classes.find { it.id == selectedClassId }?.name ?: "Zgjidh klasen",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Klasa") },
                        trailingIcon = { IconButton(onClick = { expandedClass = true }) { Icon(Icons.Default.ArrowDropDown, null) } },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(expanded = expandedClass, onDismissRequest = { expandedClass = false }) {
                        classes.forEach { c ->
                            DropdownMenuItem(
                                text = { Text(c.name) },
                                onClick = {
                                    selectedClassId = c.id
                                    selectedStudentId = null
                                    expandedClass = false
                                    coroutineScope.launch { viewModel.loadStudentsInClass(c.id) }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Dropdown Studenti
                    var expandedStudent by remember { mutableStateOf(false) }
                    OutlinedTextField(
                        value = studentsInClass.find { it.id == selectedStudentId }?.let { "${it.firstName} ${it.lastName}" } ?: "Zgjidh studentin",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Studenti") },
                        trailingIcon = { IconButton(onClick = { if (selectedClassId != null) expandedStudent = true }) { Icon(Icons.Default.ArrowDropDown, null) } },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = selectedClassId != null
                    )
                    DropdownMenu(expanded = expandedStudent, onDismissRequest = { expandedStudent = false }) {
                        studentsInClass.forEach { s ->
                            DropdownMenuItem(
                                text = { Text("${s.firstName} ${s.lastName}") },
                                onClick = { selectedStudentId = s.id; expandedStudent = false }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Dropdown Nota
                    var expandedGrade by remember { mutableStateOf(false) }
                    val gradeOptions = listOf(
                        4 to "Nuk kaloi",
                        6 to "6",
                        7 to "7",
                        8 to "8",
                        9 to "9",
                        10 to "10"
                    )
                    OutlinedTextField(
                        value = gradeOptions.find { it.first == selectedGrade }?.second ?: "Zgjidh noten",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Nota") },
                        trailingIcon = { IconButton(onClick = { expandedGrade = true }) { Icon(Icons.Default.ArrowDropDown, null) } },
                        modifier = Modifier.fillMaxWidth()
                    )
                    DropdownMenu(expanded = expandedGrade, onDismissRequest = { expandedGrade = false }) {
                        gradeOptions.forEach { (value, label) ->
                            DropdownMenuItem(
                                text = { Text(label) },
                                onClick = { selectedGrade = value; expandedGrade = false }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Input per piket (1-100)
                    OutlinedTextField(
                        value = percentageText,
                        onValueChange = {
                            if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() in 0..100)) {
                                percentageText = it
                            }
                        },
                        label = { Text("Piket (%)") },
                        trailingIcon = { Icon(Icons.Default.Percent, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = feedback,
                        onValueChange = { feedback = it },
                        label = { Text("Komenti (opsional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val studentId = selectedStudentId
                        val classId = selectedClassId
                        val grade = selectedGrade
                        val gradeType = selectedGradeType
                        val feedbackText = feedback.trim()
                        val percentage = percentageText.toIntOrNull()

                        if (studentId != null && classId != null && grade != null && gradeType != null) {
                            coroutineScope.launch {
                                viewModel.addGrade(
                                    studentId = studentId,
                                    classId = classId,
                                    gradeValue = grade.toDouble(),
                                    percentage = percentage,
                                    gradeType = gradeType,
                                    feedback = if (feedbackText.isEmpty()) null else feedbackText
                                )
                            }
                            selectedClassId = null
                            selectedStudentId = null
                            selectedGrade = null
                            selectedGradeType = null
                            percentageText = ""
                            feedback = ""
                            showDialog = false
                        }
                    },
                    enabled = selectedStudentId != null && selectedClassId != null && selectedGrade != null && selectedGradeType != null
                ) { Text("Ruaj") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Anulo") } }
        )
    }
}

@Composable
fun ProfProfileTab(professor: Professor?) {
    val context = LocalContext.current
    val activity = context as? FragmentActivity

    var biometricEnabled by remember { mutableStateOf(PreferencesHelper.isBiometricEnabled(context)) }
    val canUseBiometric = remember { BiometricHelper.canAuthenticate(context) }

    if (professor == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(100.dp), tint = MaterialTheme.colorScheme.primary)

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "${professor.firstName} ${professor.lastName}", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Text(text = professor.publicId, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(32.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfProfileRow("Telefoni", professor.phone)
                    ProfProfileRow("Email", professor.email)
                    ProfProfileRow("Edukimi", professor.education ?: "Pa te dhena")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Biometric settings
            if (canUseBiometric) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Siguria", fontWeight = FontWeight.Bold, fontSize = 16.sp)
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
fun ProfProfileRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}