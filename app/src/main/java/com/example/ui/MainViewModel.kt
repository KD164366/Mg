package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserAccount
import com.example.data.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class Screen {
    object SignIn : Screen()
    object Main : Screen()
    data class PdfViewer(val title: String, val url: String) : Screen()
    data class QuizPlay(val setNumber: Int) : Screen()
    object Admin : Screen()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AppRepository(database.appDao())
    }

    // Active Screen state
    private val _currentScreen = MutableStateFlow<Screen>(Screen.SignIn)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Current User State
    private val _currentUser = MutableStateFlow<UserAccount?>(null)
    val currentUser: StateFlow<UserAccount?> = _currentUser.asStateFlow()

    // Admin Auth State
    private val _isAdminAuthenticated = MutableStateFlow(false)
    val isAdminAuthenticated: StateFlow<Boolean> = _isAdminAuthenticated.asStateFlow()

    // Database Flows
    val userAccounts: StateFlow<List<UserAccount>> = repository.allUserAccounts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val pdfLessons: StateFlow<List<PdfLesson>> = repository.allPdfLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val mcqQuestions: StateFlow<List<McqQuestion>> = repository.allMcqQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userProgressList: StateFlow<List<UserProgress>> = repository.allUserProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val appSettings: StateFlow<AppSettings?> = repository.appSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun navigateTo(screen: Screen) {
        _currentScreen.value = screen
    }

    fun signInUser(email: String, name: String) {
        viewModelScope.launch {
            val user = UserAccount(email = email, name = name, loginTime = System.currentTimeMillis())
            _currentUser.value = user
            repository.logUserSignIn(email, name)
            _currentScreen.value = Screen.Main
        }
    }

    fun authenticateAdmin(password: String): Boolean {
        if (password == "164366") {
            _isAdminAuthenticated.value = true
            return true
        }
        return false
    }

    fun logoutAdmin() {
        _isAdminAuthenticated.value = false
    }

    fun addPdfLesson(gradeCategory: String, lessonNumber: String, url: String) {
        viewModelScope.launch {
            repository.savePdfLesson(gradeCategory, lessonNumber, url)
        }
    }

    fun deletePdfLesson(id: Int) {
        viewModelScope.launch {
            repository.deletePdfLesson(id)
        }
    }

    fun addMcqQuestion(mcq: McqQuestion) {
        viewModelScope.launch {
            repository.saveMcqQuestion(mcq)
        }
    }

    fun deleteMcqQuestion(mcq: McqQuestion) {
        viewModelScope.launch {
            repository.deleteMcqQuestion(mcq)
        }
    }

    fun submitQuizScore(setNumber: Int, score: Int, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch {
            val unlockedNext = repository.updateQuizResult(setNumber, score)
            onComplete(unlockedNext)
        }
    }

    fun updateSettings(announcementText: String, whatsappNumber: String) {
        viewModelScope.launch {
            repository.saveAppSettings(announcementText, whatsappNumber)
        }
    }
}
