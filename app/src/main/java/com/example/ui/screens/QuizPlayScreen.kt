package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.McqQuestion
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldSecondary
import com.example.ui.theme.IncorrectRed
import com.example.ui.theme.MaroonPrimary
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizPlayScreen(
    setNumber: Int,
    questions: List<McqQuestion>,
    onBackClick: () -> Unit,
    onSubmitResult: (score: Int, onComplete: (Boolean) -> Unit) -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var isAnswered by remember { mutableStateOf(false) }
    var isQuizFinished by remember { mutableStateOf(false) }
    var unlockedNextSet by remember { mutableStateOf(false) }

    val currentQuestion = questions.getOrNull(currentIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "0$setNumber කොටස - දෛනික බහුවරණ",
                        fontWeight = FontWeight.Bold,
                        color = GoldAccent
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = GoldAccent
                        )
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
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (questions.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "මෙම කොටසේ ප්‍රශ්න නොමැත",
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            } else if (!isQuizFinished && currentQuestion != null) {
                // Active Quiz Card
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    // Progress Indicator Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ප්‍රශ්නය ${currentIndex + 1} / ${questions.size}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaroonPrimary
                        )
                        Text(
                            text = "ලකුණු: $score",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldSecondary
                        )
                    }

                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / questions.size },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = GoldAccent,
                        trackColor = MaroonPrimary.copy(alpha = 0.15f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Question Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            item {
                                Text(
                                    text = currentQuestion.questionText,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )
                            }

                            val options = listOf(
                                "i. " + currentQuestion.option1,
                                "ii. " + currentQuestion.option2,
                                "iii. " + currentQuestion.option3,
                                "iv. " + currentQuestion.option4,
                                "v. " + currentQuestion.option5
                            )

                            items(options.size) { optionIdx ->
                                val optionText = options[optionIdx]
                                val isCorrect = optionIdx == currentQuestion.correctIndex
                                val isSelected = selectedOptionIndex == optionIdx

                                val containerColor = when {
                                    !isAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                    isCorrect -> CorrectGreen.copy(alpha = 0.2f)
                                    isSelected && !isCorrect -> IncorrectRed.copy(alpha = 0.2f)
                                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                }

                                val borderColor = when {
                                    !isAnswered -> if (isSelected) MaroonPrimary else Color.Transparent
                                    isCorrect -> CorrectGreen
                                    isSelected && !isCorrect -> IncorrectRed
                                    else -> Color.Transparent
                                }

                                val textColor = when {
                                    !isAnswered -> MaterialTheme.colorScheme.onSurface
                                    isCorrect -> CorrectGreen
                                    isSelected && !isCorrect -> IncorrectRed
                                    else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                }

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(2.dp, borderColor, RoundedCornerShape(12.dp))
                                        .clickable(enabled = !isAnswered) {
                                            selectedOptionIndex = optionIdx
                                            isAnswered = true
                                            if (isCorrect) {
                                                score++
                                            }
                                        },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = containerColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = optionText,
                                            fontSize = 15.sp,
                                            fontWeight = if (isSelected || isCorrect && isAnswered) FontWeight.Bold else FontWeight.Normal,
                                            color = textColor,
                                            modifier = Modifier.weight(1f)
                                        )

                                        if (isAnswered) {
                                            if (isCorrect) {
                                                Icon(
                                                    imageVector = Icons.Default.CheckCircle,
                                                    contentDescription = "Correct",
                                                    tint = CorrectGreen
                                                )
                                            } else if (isSelected) {
                                                Icon(
                                                    imageVector = Icons.Default.Cancel,
                                                    contentDescription = "Incorrect",
                                                    tint = IncorrectRed
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Next / Finish Button
                    if (isAnswered) {
                        Button(
                            onClick = {
                                if (currentIndex < questions.size - 1) {
                                    currentIndex++
                                    selectedOptionIndex = null
                                    isAnswered = false
                                } else {
                                    onSubmitResult(score) { unlocked ->
                                        unlockedNextSet = unlocked
                                        isQuizFinished = true
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaroonPrimary, contentColor = GoldAccent)
                        ) {
                            Text(
                                text = if (currentIndex < questions.size - 1) "ඊළඟ ප්‍රශ්නය (Next)" else "ප්‍රතිඵල නරඹන්න (Finish)",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            } else if (isQuizFinished) {
                // Quiz Finish Results View with Confetti if score >= 7
                Box(modifier = Modifier.fillMaxSize()) {
                    if (score >= 7) {
                        ConfettiEffect()
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = if (score >= 7) Icons.Default.Star else Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = if (score >= 7) GoldAccent else MaroonPrimary,
                                    modifier = Modifier.size(72.dp)
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = if (score >= 7) "ඉතා විශිෂ්ටයි!" else "නැවත උත්සාහ කරන්න",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (score >= 7) CorrectGreen else MaroonPrimary,
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "ඔබගේ ලකුණු ප්‍රමාණය: $score / ${questions.size}",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                if (score >= 7) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Card(
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(containerColor = CorrectGreen.copy(alpha = 0.15f))
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(Icons.Default.LockOpen, contentDescription = null, tint = CorrectGreen)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = "ඊළඟ ප්‍රශ්න කොටස අගුළු ඇරුණි!",
                                                color = CorrectGreen,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(24.dp))

                                Button(
                                    onClick = {
                                        currentIndex = 0
                                        selectedOptionIndex = null
                                        score = 0
                                        isAnswered = false
                                        isQuizFinished = false
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent, contentColor = MaroonPrimary)
                                ) {
                                    Text("නැවත උත්සාහ කරන්න (Retry)", fontWeight = FontWeight.Bold)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                OutlinedButton(
                                    onClick = onBackClick,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("ආපසු යන්න (Back to List)", fontWeight = FontWeight.Bold)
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
fun ConfettiEffect() {
    val particles = remember {
        List(40) {
            ConfettiParticle(
                x = Random.nextFloat(),
                y = Random.nextFloat() * 0.2f,
                color = listOf(GoldAccent, CorrectGreen, MaroonPrimary, Color.Cyan, Color.Magenta).random(),
                radius = Random.nextFloat() * 12f + 8f,
                speed = Random.nextFloat() * 400f + 200f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "Confetti")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing)
        ),
        label = "Progress"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { p ->
            val curY = (p.y * size.height + progress * p.speed) % size.height
            val curX = p.x * size.width
            drawCircle(
                color = p.color,
                radius = p.radius,
                center = Offset(curX, curY)
            )
        }
    }
}

data class ConfettiParticle(
    val x: Float,
    val y: Float,
    val color: Color,
    val radius: Float,
    val speed: Float
)
