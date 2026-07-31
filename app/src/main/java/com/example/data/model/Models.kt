package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_accounts")
data class UserAccount(
    @PrimaryKey val email: String,
    val name: String,
    val photoUrl: String? = null,
    val loginTime: Long = System.currentTimeMillis()
)

@Entity(tableName = "pdf_lessons")
data class PdfLesson(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val gradeCategory: String, // "Grade 12 BC" or "Grade 13 BC"
    val lessonNumber: String,  // e.g. "පලමු පාඩම", "දෙවන පාඩම"
    val pdfUrl: String
)

@Entity(tableName = "mcq_questions")
data class McqQuestion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val setNumber: Int, // 1 for 01 කොටස, 2 for 02 කොටස, etc.
    val questionText: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val option5: String,
    val correctIndex: Int // 0..4 (0-indexed for option1..option5)
)

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val setNumber: Int,
    val bestScore: Int,
    val isUnlocked: Boolean = false,
    val isCompleted: Boolean = false
)

@Entity(tableName = "app_settings")
data class AppSettings(
    @PrimaryKey val id: Int = 1,
    val announcementText: String,
    val whatsappNumber: String
)
