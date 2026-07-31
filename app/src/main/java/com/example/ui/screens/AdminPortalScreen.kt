package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserAccount
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.MaroonPrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPortalScreen(
    isAuthenticated: Boolean,
    userAccounts: List<UserAccount>,
    pdfLessons: List<PdfLesson>,
    mcqs: List<McqQuestion>,
    appSettings: AppSettings?,
    onAuthenticate: (password: String) -> Boolean,
    onBackClick: () -> Unit,
    onAddPdf: (grade: String, lessonNumber: String, url: String) -> Unit,
    onDeletePdf: (id: Int) -> Unit,
    onAddMcq: (mcq: McqQuestion) -> Unit,
    onDeleteMcq: (mcq: McqQuestion) -> Unit,
    onSaveSettings: (announcement: String, whatsapp: String) -> Unit
) {
    var passwordInput by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf(false) }

    if (!isAuthenticated) {
        // Password Prompt Screen
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Admin Access Lock", color = GoldAccent, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GoldAccent)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaroonPrimary)
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Lock",
                            tint = MaroonPrimary,
                            modifier = Modifier.size(64.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "ඇඩ්මින් අගුල (Admin Login)",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = passwordInput,
                            onValueChange = {
                                passwordInput = it
                                passwordError = false
                            },
                            label = { Text("මුරපදය ඇතුළත් කරන්න (Password)") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            isError = passwordError,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        if (passwordError) {
                            Text(
                                text = "වැරදි මුරපදයකි. නැවත උත්සාහ කරන්න.",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = {
                                val success = onAuthenticate(passwordInput)
                                if (!success) {
                                    passwordError = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary, contentColor = GoldAccent)
                        ) {
                            Text("අගුළු අරින්න (Unlock)", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    } else {
        // Authenticated Admin Dashboard
        var selectedTab by remember { mutableIntStateOf(0) }
        val tabs = listOf("Users (${userAccounts.size})", "PDF Tutes", "MCQ Quizzes", "Notice & WhatsApp")

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Admin Control Panel", color = GoldAccent, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GoldAccent)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaroonPrimary)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaroonPrimary,
                    contentColor = GoldAccent
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title, fontWeight = FontWeight.Bold) }
                        )
                    }
                }

                Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    when (selectedTab) {
                        0 -> AdminUserListTab(userAccounts)
                        1 -> AdminPdfTab(pdfLessons, onAddPdf, onDeletePdf)
                        2 -> AdminMcqTab(mcqs, onAddMcq, onDeleteMcq)
                        3 -> AdminSettingsTab(appSettings, onSaveSettings)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminUserListTab(users: List<UserAccount>) {
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()) }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Text(
                text = "ලොග් වූ Google Accounts ප්‍රමාණය: ${users.size}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaroonPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        items(users) { user ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = MaroonPrimary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(user.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(user.email, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "Log in: " + dateFormat.format(Date(user.loginTime)),
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPdfTab(
    pdfLessons: List<PdfLesson>,
    onAddPdf: (grade: String, lessonNumber: String, url: String) -> Unit,
    onDeletePdf: (id: Int) -> Unit
) {
    var gradeCategory by remember { mutableStateOf("Grade 12 BC") }
    var lessonNumber by remember { mutableStateOf("") }
    var pdfUrl by remember { mutableStateOf("") }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("අලුත් PDF එකක් එකතු කරන්න", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaroonPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = gradeCategory == "Grade 12 BC",
                            onClick = { gradeCategory = "Grade 12 BC" },
                            label = { Text("Grade 12 BC") }
                        )
                        FilterChip(
                            selected = gradeCategory == "Grade 13 BC",
                            onClick = { gradeCategory = "Grade 13 BC" },
                            label = { Text("Grade 13 BC") }
                        )
                    }

                    OutlinedTextField(
                        value = lessonNumber,
                        onValueChange = { lessonNumber = it },
                        label = { Text("පාඩමේ නම (e.g. දහතුන්වන පාඩම)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = pdfUrl,
                        onValueChange = { pdfUrl = it },
                        label = { Text("Google Drive PDF Link") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (lessonNumber.isNotBlank() && pdfUrl.isNotBlank()) {
                                onAddPdf(gradeCategory, lessonNumber.trim(), pdfUrl.trim())
                                lessonNumber = ""
                                pdfUrl = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PDF එකතු කරන්න")
                    }
                }
            }
        }

        item {
            Text("පවතින PDF ලැයිස්තුව", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp))
        }

        items(pdfLessons) { pdf ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${pdf.gradeCategory} - ${pdf.lessonNumber}", fontWeight = FontWeight.Bold)
                        Text(pdf.pdfUrl, fontSize = 12.sp, color = Color.Gray)
                    }
                    IconButton(onClick = { onDeletePdf(pdf.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminMcqTab(
    mcqs: List<McqQuestion>,
    onAddMcq: (mcq: McqQuestion) -> Unit,
    onDeleteMcq: (mcq: McqQuestion) -> Unit
) {
    var setNumber by remember { mutableIntStateOf(1) }
    var questionText by remember { mutableStateOf("") }
    var opt1 by remember { mutableStateOf("") }
    var opt2 by remember { mutableStateOf("") }
    var opt3 by remember { mutableStateOf("") }
    var opt4 by remember { mutableStateOf("") }
    var opt5 by remember { mutableStateOf("") }
    var correctIndex by remember { mutableIntStateOf(0) }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("අලුත් MCQ ප්‍රශ්නයක් එකතු කරන්න", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaroonPrimary)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = setNumber.toString(),
                        onValueChange = { setNumber = it.toIntOrNull() ?: 1 },
                        label = { Text("කොටස (Set # e.g. 1, 2, 3...)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = questionText,
                        onValueChange = { questionText = it },
                        label = { Text("ප්‍රශ්නය (Question Text)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(value = opt1, onValueChange = { opt1 = it }, label = { Text("පිළිතුර i") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = opt2, onValueChange = { opt2 = it }, label = { Text("පිළිතුර ii") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = opt3, onValueChange = { opt3 = it }, label = { Text("පිළිතුර iii") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = opt4, onValueChange = { opt4 = it }, label = { Text("පිළිතුර iv") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = opt5, onValueChange = { opt5 = it }, label = { Text("පිළිතුර v") }, modifier = Modifier.fillMaxWidth())

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("නිවැරදි පිළිතුර තෝරන්න (Index 0..4):", fontWeight = FontWeight.SemiBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        (0..4).forEach { idx ->
                            FilterChip(
                                selected = correctIndex == idx,
                                onClick = { correctIndex = idx },
                                label = { Text("${idx + 1}") }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (questionText.isNotBlank() && opt1.isNotBlank()) {
                                onAddMcq(
                                    McqQuestion(
                                        setNumber = setNumber,
                                        questionText = questionText,
                                        option1 = opt1,
                                        option2 = opt2,
                                        option3 = opt3,
                                        option4 = opt4,
                                        option5 = opt5,
                                        correctIndex = correctIndex
                                    )
                                )
                                questionText = ""
                                opt1 = ""; opt2 = ""; opt3 = ""; opt4 = ""; opt5 = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("ප්‍රශ්නය එකතු කරන්න")
                    }
                }
            }
        }

        items(mcqs) { mcq ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(" Set ${mcq.setNumber}: ${mcq.questionText}", fontWeight = FontWeight.Bold)
                        Text("Ans: Option ${mcq.correctIndex + 1}", fontSize = 12.sp, color = MaroonPrimary)
                    }
                    IconButton(onClick = { onDeleteMcq(mcq) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminSettingsTab(
    appSettings: AppSettings?,
    onSaveSettings: (announcement: String, whatsapp: String) -> Unit
) {
    var announcement by remember(appSettings) { mutableStateOf(appSettings?.announcementText ?: "") }
    var whatsapp by remember(appSettings) { mutableStateOf(appSettings?.whatsappNumber ?: "0725197825") }
    var isSaved by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("පන්ති නිවේදනය වෙනස් කරන්න (Class Announcement)", fontWeight = FontWeight.Bold, color = MaroonPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = announcement,
                    onValueChange = { announcement = it; isSaved = false },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("WhatsApp අංකය වෙනස් කරන්න", fontWeight = FontWeight.Bold, color = MaroonPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = whatsapp,
                    onValueChange = { whatsapp = it; isSaved = false },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        onSaveSettings(announcement.trim(), whatsapp.trim())
                        isSaved = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary)
                ) {
                    Text("තොරතුරු සුරකින්න (Save Settings)")
                }

                if (isSaved) {
                    Text("සාර්ථකව සුරකින ලදී!", color = MaterialTheme.colorScheme.primary, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}
