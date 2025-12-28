package com.example.eduflow.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import com.example.eduflow.viewmodel.NotificationViewModel
import com.example.eduflow.data.entities.Notification
import com.example.eduflow.data.entities.ClassEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentNotificationScreen(
    classIds: List<Int>,
    onBack: () -> Unit,
    viewModel: NotificationViewModel = viewModel()
) {
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(classIds) {
        viewModel.loadForStudent(classIds)
    }

    val notifications by viewModel.notifications.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Njoftimet") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Mbrapa")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Nuk ka njoftime")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(notifications) { notification ->
                    NotificationCard(
                        notification = notification,
                        onClick = {
                            coroutineScope.launch {
                                viewModel.markAsRead(notification.id, classIds)
                            }
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessorNotificationScreen(
    professorId: Int,
    classes: List<ClassEntity>,
    onBack: () -> Unit,
    viewModel: NotificationViewModel = viewModel()
) {
    val coroutineScope = rememberCoroutineScope()
    var showDialog by remember { mutableStateOf(false) }
    var titleInput by remember { mutableStateOf("") }
    var messageInput by remember { mutableStateOf("") }
    var classIdSelected by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(professorId) {
        viewModel.loadByProfessor(professorId)
    }

    val notifications by viewModel.notifications.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Njoftimet") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Mbrapa")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Shto")
            }
        }
    ) { paddingValues ->
        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Nuk keni derguar njoftime")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(notifications) { notification ->
                    NotificationCard(notification = notification, onClick = { })
                }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = {
                    showDialog = false
                    titleInput = ""
                    messageInput = ""
                    classIdSelected = null
                },
                title = { Text("Njoftim i Ri") },
                text = {
                    Column {
                        // Dropdown per klasen
                        var expanded by remember { mutableStateOf(false) }
                        OutlinedTextField(
                            value = classes.find { it.id == classIdSelected }?.name ?: "Zgjidh klasen",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Klasa") },
                            trailingIcon = {
                                IconButton(onClick = { expanded = true }) {
                                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            classes.forEach { classEntity ->
                                DropdownMenuItem(
                                    text = { Text(classEntity.name) },
                                    onClick = {
                                        classIdSelected = classEntity.id
                                        expanded = false
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = titleInput,
                            onValueChange = { titleInput = it },
                            label = { Text("Titulli") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = messageInput,
                            onValueChange = { messageInput = it },
                            label = { Text("Mesazhi") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val cId = classIdSelected
                            val tit = titleInput
                            val msg = messageInput
                            if (cId != null && tit.isNotEmpty() && msg.isNotEmpty()) {
                                coroutineScope.launch {
                                    viewModel.sendNotification(tit, msg, professorId, cId)
                                }
                                titleInput = ""
                                messageInput = ""
                                classIdSelected = null
                                showDialog = false
                            }
                        },
                        enabled = titleInput.isNotEmpty() && messageInput.isNotEmpty() && classIdSelected != null
                    ) {
                        Text("Dergo")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showDialog = false
                        titleInput = ""
                        messageInput = ""
                        classIdSelected = null
                    }) {
                        Text("Anulo")
                    }
                }
            )
        }
    }
}

@Composable
fun NotificationCard(notification: Notification, onClick: () -> Unit) {
    val cardColor = if (notification.isRead) {
        MaterialTheme.colorScheme.surface
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = notification.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                if (!notification.isRead) {
                    Icon(
                        imageVector = Icons.Default.FiberNew,
                        contentDescription = "E re",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = notification.message, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = notification.createdAt, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}