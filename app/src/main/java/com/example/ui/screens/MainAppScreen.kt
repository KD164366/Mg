package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserAccount
import com.example.data.model.UserProgress
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldSecondary
import com.example.ui.theme.MaroonPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(
    currentUser: UserAccount?,
    pdfLessons: List<PdfLesson>,
    mcqQuestions: List<McqQuestion>,
    userProgressList: List<UserProgress>,
    appSettings: AppSettings?,
    onOpenPdfViewer: (title: String, url: String) -> Unit,
    onPlayQuiz: (setNumber: Int) -> Unit,
    onAdminClick: () -> Unit
) {
    val context = LocalContext.current
    var selectedBottomTab by remember { mutableIntStateOf(0) }

    val whatsappNum = appSettings?.whatsappNumber ?: "0725197825"
    val announcementText = appSettings?.announcementText
        ?: "සියලුම පන්ති රාත්‍රී 8.30 සිට 10.30 දක්වා පැවැත්වෙන බව එය සතිය සෑම දවසකමත් සෙනසුරාදා ඉරිදා හැර සියලුම දවස්වල පැවැත්වෙන බව කරුණාවෙන් සලකන්න"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Dilshan with BC",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = GoldAccent
                        )
                    }
                },
                actions = {
                    // WhatsApp Direct Contact Button
                    Card(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clickable {
                                val cleanNum = whatsappNum.replace("^0".toRegex(), "94").replace("[^0-9]".toRegex(), "")
                                val formattedNum = if (cleanNum.startsWith("94")) cleanNum else "94$cleanNum"
                                val url = "https://api.whatsapp.com/send?phone=$formattedNum&text=Contact%20with%20Dilshan%20Nawarathna"
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                context.startActivity(intent)
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = CorrectGreen)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "WhatsApp",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Admin Access Button
                    IconButton(onClick = onAdminClick) {
                        Icon(Icons.Default.Lock, contentDescription = "Admin Lock", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaroonPrimary)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaroonPrimary,
                contentColor = GoldAccent
            ) {
                NavigationBarItem(
                    selected = selectedBottomTab == 0,
                    onClick = { selectedBottomTab = 0 },
                    icon = { Icon(Icons.Default.Book, contentDescription = null) },
                    label = { Text("ටියුට්ස් (PDF)", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaroonPrimary,
                        selectedTextColor = GoldAccent,
                        indicatorColor = GoldAccent,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        unselectedTextColor = Color.White.copy(alpha = 0.7f)
                    )
                )
                NavigationBarItem(
                    selected = selectedBottomTab == 1,
                    onClick = { selectedBottomTab = 1 },
                    icon = { Icon(Icons.Default.Quiz, contentDescription = null) },
                    label = { Text("දෛනික MCQs", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaroonPrimary,
                        selectedTextColor = GoldAccent,
                        indicatorColor = GoldAccent,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        unselectedTextColor = Color.White.copy(alpha = 0.7f)
                    )
                )
                NavigationBarItem(
                    selected = selectedBottomTab == 2,
                    onClick = { selectedBottomTab = 2 },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("මා පිළිබඳව", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaroonPrimary,
                        selectedTextColor = GoldAccent,
                        indicatorColor = GoldAccent,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        unselectedTextColor = Color.White.copy(alpha = 0.7f)
                    )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Top Marquee Class Announcement Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.15f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notice",
                        tint = MaroonPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = announcementText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 18.sp
                    )
                }
            }

            // Tab Content Body
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp)
            ) {
                when (selectedBottomTab) {
                    0 -> PdfTutesTab(pdfLessons, onOpenPdfViewer)
                    1 -> McqQuizTab(mcqQuestions, userProgressList, onPlayQuiz)
                    2 -> ProfileTab(currentUser, whatsappNum, onAdminClick)
                }
            }
        }
    }
}

@Composable
fun PdfTutesTab(
    pdfLessons: List<PdfLesson>,
    onOpenPdfViewer: (title: String, url: String) -> Unit
) {
    val context = LocalContext.current
    var selectedGrade by remember { mutableStateOf("Grade 12 BC") }

    Column(modifier = Modifier.fillMaxSize()) {
        // Grade Selector Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { selectedGrade = "Grade 12 BC" },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedGrade == "Grade 12 BC") MaroonPrimary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (selectedGrade == "Grade 12 BC") GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Text("Grade 12 BC", fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = { selectedGrade = "Grade 13 BC" },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedGrade == "Grade 13 BC") MaroonPrimary else MaterialTheme.colorScheme.surfaceVariant,
                    contentColor = if (selectedGrade == "Grade 13 BC") GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Text("Grade 13 BC", fontWeight = FontWeight.Bold)
            }
        }

        val filteredPdfs = pdfLessons.filter { it.gradeCategory == selectedGrade }

        if (filteredPdfs.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("මෙම කොටසේ PDF ටියුට්ස් නොමැත", color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredPdfs) { pdf ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Book,
                                    contentDescription = null,
                                    tint = MaroonPrimary,
                                    modifier = Modifier.size(28.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = pdf.lessonNumber,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Visit and Download Buttons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // Visit Button
                                Button(
                                    onClick = {
                                        onOpenPdfViewer(pdf.lessonNumber, pdf.pdfUrl)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaroonPrimary,
                                        contentColor = GoldAccent
                                    )
                                ) {
                                    Icon(Icons.Default.Visibility, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Visit (නැරඹීමට)", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }

                                // Download Button
                                OutlinedButton(
                                    onClick = {
                                        val downloadIntent = Intent(Intent.ACTION_VIEW, Uri.parse(pdf.pdfUrl))
                                        context.startActivity(downloadIntent)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        contentColor = MaroonPrimary
                                    )
                                ) {
                                    Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Download", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun McqQuizTab(
    mcqQuestions: List<McqQuestion>,
    userProgressList: List<UserProgress>,
    onPlayQuiz: (setNumber: Int) -> Unit
) {
    val sets = (1..5).toList()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "දෛනික බහුවරණ ප්‍රශ්න (Daily MCQs)",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaroonPrimary,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(sets) { setNum ->
                val progress = userProgressList.find { it.setNumber == setNum }
                val isUnlocked = progress?.isUnlocked == true || setNum == 1
                val bestScore = progress?.bestScore ?: 0
                val isCompleted = progress?.isCompleted == true

                val setMcqs = mcqQuestions.filter { it.setNumber == setNum }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = isUnlocked) {
                            onPlayQuiz(setNum)
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 4.dp else 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(if (isUnlocked) MaroonPrimary else Color.Gray),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isUnlocked) Icons.Default.Quiz else Icons.Default.Lock,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "0$setNum කොටස",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else Color.Gray
                            )
                            Text(
                                text = "ප්‍රශ්න ${if (setMcqs.isNotEmpty()) setMcqs.size else 10} ක් අඩංගු වේ",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (isCompleted) {
                                Text(
                                    text = "උසස්ම ලකුණු: $bestScore / 10",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CorrectGreen,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }

                        if (!isUnlocked) {
                            Text(
                                text = "අගුළු දමා ඇත",
                                fontSize = 11.sp,
                                color = Color.Red,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Button(
                                onClick = { onPlayQuiz(setNum) },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary, contentColor = GoldAccent)
                            ) {
                                Text("ආරම්භ කරන්න", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileTab(
    currentUser: UserAccount?,
    whatsappNum: String,
    onAdminClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(MaroonPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = currentUser?.name ?: "සම්බන්ධ වූ ශිෂ්‍යයා",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = currentUser?.email ?: "student@gmail.com",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val cleanNum = whatsappNum.replace("^0".toRegex(), "94").replace("[^0-9]".toRegex(), "")
                        val formattedNum = if (cleanNum.startsWith("94")) cleanNum else "94$cleanNum"
                        val url = "https://api.whatsapp.com/send?phone=$formattedNum&text=Contact%20with%20Dilshan%20Nawarathna"
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen)
                ) {
                    Text("WhatsApp හරහා Dilshan නවරත්න මහතා හා සම්බන්ධ වන්න", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onAdminClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = MaroonPrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ඇඩ්මින් පාලන පුවරුව (Admin Portal)", color = MaroonPrimary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
