package com.example.eduflow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.eduflow.ui.screens.LoginScreen
import com.example.eduflow.ui.screens.StudentNotificationScreen
import com.example.eduflow.ui.screens.ProfessorNotificationScreen
import com.example.eduflow.ui.screens.student.StudentDashboard
import com.example.eduflow.ui.screens.professor.ProfessorDashboard
import com.example.eduflow.data.entities.ClassEntity

object Routes {
    const val LOGIN = "login"
    const val STUDENT_DASHBOARD = "student_dashboard/{studentId}"
    const val PROFESSOR_DASHBOARD = "professor_dashboard/{professorId}"
    const val STUDENT_NOTIFICATIONS = "student_notifications"
    const val PROFESSOR_NOTIFICATIONS = "professor_notifications/{professorId}"
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Ruan classIds dhe classes per navigim
    var studentClassIds: List<Int> = emptyList()
    var professorClasses: List<ClassEntity> = emptyList()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { userType, personId ->
                    if (userType == "student") {
                        navController.navigate("student_dashboard/$personId") {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    } else {
                        navController.navigate("professor_dashboard/$personId") {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(Routes.STUDENT_DASHBOARD) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId")?.toIntOrNull() ?: 0
            StudentDashboard(
                studentId = studentId,
                onLogout = {
                    navController.navigate(Routes.LOGIN) { popUpTo(0) { inclusive = true } }
                },
                onNotificationClick = { classIds ->
                    studentClassIds = classIds
                    navController.navigate(Routes.STUDENT_NOTIFICATIONS)
                }
            )
        }

        composable(Routes.PROFESSOR_DASHBOARD) { backStackEntry ->
            val professorId = backStackEntry.arguments?.getString("professorId")?.toIntOrNull() ?: 0
            ProfessorDashboard(
                professorId = professorId,
                onLogout = {
                    navController.navigate(Routes.LOGIN) { popUpTo(0) { inclusive = true } }
                },
                onNotificationClick = { classes ->
                    professorClasses = classes
                    navController.navigate("professor_notifications/$professorId")
                }
            )
        }

        composable(Routes.STUDENT_NOTIFICATIONS) {
            StudentNotificationScreen(
                classIds = studentClassIds,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PROFESSOR_NOTIFICATIONS) { backStackEntry ->
            val professorId = backStackEntry.arguments?.getString("professorId")?.toIntOrNull() ?: 0
            ProfessorNotificationScreen(
                professorId = professorId,
                classes = professorClasses,
                onBack = { navController.popBackStack() }
            )
        }
    }
}