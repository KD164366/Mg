package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.Screen
import com.example.ui.screens.AdminPortalScreen
import com.example.ui.screens.MainAppScreen
import com.example.ui.screens.PdfViewerScreen
import com.example.ui.screens.QuizPlayScreen
import com.example.ui.screens.SignInScreen
import com.example.ui.theme.DilshanBCTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DilshanBCTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DilshanBCAppContent(viewModel)
                }
            }
        }
    }
}

@Composable
fun DilshanBCAppContent(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val isAdminAuthenticated by viewModel.isAdminAuthenticated.collectAsStateWithLifecycle()
    val userAccounts by viewModel.userAccounts.collectAsStateWithLifecycle()
    val pdfLessons by viewModel.pdfLessons.collectAsStateWithLifecycle()
    val mcqQuestions by viewModel.mcqQuestions.collectAsStateWithLifecycle()
    val userProgressList by viewModel.userProgressList.collectAsStateWithLifecycle()
    val appSettings by viewModel.appSettings.collectAsStateWithLifecycle()

    Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
        when (screen) {
            is Screen.SignIn -> {
                SignInScreen(
                    onSignInSuccess = { email, name ->
                        viewModel.signInUser(email, name)
                    },
                    onAdminLoginClick = {
                        viewModel.navigateTo(Screen.Admin)
                    }
                )
            }

            is Screen.Main -> {
                MainAppScreen(
                    currentUser = currentUser,
                    pdfLessons = pdfLessons,
                    mcqQuestions = mcqQuestions,
                    userProgressList = userProgressList,
                    appSettings = appSettings,
                    onOpenPdfViewer = { title, url ->
                        viewModel.navigateTo(Screen.PdfViewer(title, url))
                    },
                    onPlayQuiz = { setNum ->
                        viewModel.navigateTo(Screen.QuizPlay(setNum))
                    },
                    onAdminClick = {
                        viewModel.navigateTo(Screen.Admin)
                    }
                )
            }

            is Screen.PdfViewer -> {
                PdfViewerScreen(
                    title = screen.title,
                    url = screen.url,
                    onBackClick = {
                        viewModel.navigateTo(Screen.Main)
                    }
                )
            }

            is Screen.QuizPlay -> {
                val questionsForSet = mcqQuestions.filter { it.setNumber == screen.setNumber }
                QuizPlayScreen(
                    setNumber = screen.setNumber,
                    questions = questionsForSet,
                    onBackClick = {
                        viewModel.navigateTo(Screen.Main)
                    },
                    onSubmitResult = { score, onComplete ->
                        viewModel.submitQuizScore(screen.setNumber, score, onComplete)
                    }
                )
            }

            is Screen.Admin -> {
                AdminPortalScreen(
                    isAuthenticated = isAdminAuthenticated,
                    userAccounts = userAccounts,
                    pdfLessons = pdfLessons,
                    mcqs = mcqQuestions,
                    appSettings = appSettings,
                    onAuthenticate = { pwd ->
                        viewModel.authenticateAdmin(pwd)
                    },
                    onBackClick = {
                        if (currentUser != null) {
                            viewModel.navigateTo(Screen.Main)
                        } else {
                            viewModel.navigateTo(Screen.SignIn)
                        }
                    },
                    onAddPdf = { grade, lessonNum, url ->
                        viewModel.addPdfLesson(grade, lessonNum, url)
                    },
                    onDeletePdf = { id ->
                        viewModel.deletePdfLesson(id)
                    },
                    onAddMcq = { mcq ->
                        viewModel.addMcqQuestion(mcq)
                    },
                    onDeleteMcq = { mcq ->
                        viewModel.deleteMcqQuestion(mcq)
                    },
                    onSaveSettings = { announcement, whatsapp ->
                        viewModel.updateSettings(announcement, whatsapp)
                    }
                )
            }
        }
    }
}
