package com.example.eduflow.viewmodel

// Application - konteksti i aplikacionit
import android.app.Application

// AndroidViewModel - ViewModel që ka qasje në Application context
import androidx.lifecycle.AndroidViewModel

// Coroutines - për operacione asinkrone
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// Databaza jonë
import com.example.eduflow.data.database.EduFlowDatabase
import com.example.eduflow.data.entities.User

// Gjendja e login-it
// sealed class - klasë që ka nënklasa të caktuara (si enum por më fleksibël)
sealed class LoginState {
    object Idle : LoginState() // Gjendja fillestare, asgjë nuk po ndodh
    object Loading : LoginState() // Po ngarkohet
    data class Success(val user: User) : LoginState() // Login i suksesshëm, ka user
    data class Error(val message: String) : LoginState() // Gabim, ka mesazh
}

// ViewModel për Login
// Menaxhon logjikën e login-it, i ndarë nga UI
class LoginViewModel(application: Application) : AndroidViewModel(application) {

    // Databaza
    private val database = EduFlowDatabase.getDatabase(application)
    private val userDao = database.userDao()

    // Gjendja e login-it që UI e vëzhgon
    // MutableStateFlow - vlerë që mund të ndryshohet dhe UI e sheh automatikisht
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    // StateFlow - versioni read-only që ekspozohet për UI
    val loginState: StateFlow<LoginState> = _loginState

    // Funksioni i login-it
    // suspend - asinkron, nuk bllokon UI
    suspend fun login(email: String, password: String) {
        // Vendos gjendjen në Loading
        _loginState.value = LoginState.Loading

        try {
            // Kërko user-in në databazë
            val user = userDao.login(email, password)

            if (user != null) {
                // Gjet user, login i suksesshëm
                _loginState.value = LoginState.Success(user)
            } else {
                // Nuk gjet, gabim
                _loginState.value = LoginState.Error("Email ose fjalekalimi gabim")
            }
        } catch (e: Exception) {
            // Gabim teknik
            _loginState.value = LoginState.Error("Gabim: ${e.message}")
        }
    }

    // Resetoje gjendjen në Idle
    fun resetState() {
        _loginState.value = LoginState.Idle
    }
}