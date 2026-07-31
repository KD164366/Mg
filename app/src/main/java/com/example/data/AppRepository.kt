package com.example.data

import com.example.data.dao.AppDao
import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserAccount
import com.example.data.model.UserProgress
import kotlinx.coroutines.flow.Flow

class AppRepository(private val dao: AppDao) {

    val allUserAccounts: Flow<List<UserAccount>> = dao.getAllUserAccounts()
    val allPdfLessons: Flow<List<PdfLesson>> = dao.getAllPdfLessons()
    val allMcqQuestions: Flow<List<McqQuestion>> = dao.getAllMcqQuestions()
    val allUserProgress: Flow<List<UserProgress>> = dao.getAllUserProgress()
    val appSettings: Flow<AppSettings?> = dao.getAppSettings()

    fun getPdfLessonsByGrade(gradeCategory: String): Flow<List<PdfLesson>> {
        return dao.getPdfLessonsByGrade(gradeCategory)
    }

    fun getMcqsForSet(setNumber: Int): Flow<List<McqQuestion>> {
        return dao.getMcqQuestionsBySet(setNumber)
    }

    suspend fun logUserSignIn(email: String, name: String, photoUrl: String? = null) {
        val user = UserAccount(email = email, name = name, photoUrl = photoUrl, loginTime = System.currentTimeMillis())
        dao.insertUserAccount(user)
    }

    suspend fun savePdfLesson(gradeCategory: String, lessonNumber: String, url: String) {
        val pdf = PdfLesson(gradeCategory = gradeCategory, lessonNumber = lessonNumber, pdfUrl = url)
        dao.insertPdfLesson(pdf)
    }

    suspend fun deletePdfLesson(id: Int) {
        dao.deletePdfLessonById(id)
    }

    suspend fun saveMcqQuestion(mcq: McqQuestion) {
        dao.insertMcqQuestion(mcq)
    }

    suspend fun deleteMcqQuestion(mcq: McqQuestion) {
        dao.deleteMcqQuestion(mcq)
    }

    suspend fun updateQuizResult(setNumber: Int, score: Int): Boolean {
        // Retrieve current progress
        val current = dao.getUserProgressBySet(setNumber) ?: UserProgress(setNumber = setNumber, bestScore = 0, isUnlocked = setNumber == 1)
        val newBest = maxOf(current.bestScore, score)
        val updated = current.copy(
            bestScore = newBest,
            isCompleted = true,
            isUnlocked = true
        )
        dao.insertUserProgress(updated)

        // Unlock next set if score >= 7
        val unlockedNext = score >= 7
        if (unlockedNext) {
            val nextSetNum = setNumber + 1
            val nextProgress = dao.getUserProgressBySet(nextSetNum) ?: UserProgress(setNumber = nextSetNum, bestScore = 0, isUnlocked = false)
            if (!nextProgress.isUnlocked) {
                dao.insertUserProgress(nextProgress.copy(isUnlocked = true))
            }
        }
        return unlockedNext
    }

    suspend fun saveAppSettings(announcement: String, whatsappNumber: String) {
        dao.saveAppSettings(AppSettings(id = 1, announcementText = announcement, whatsappNumber = whatsappNumber))
    }
}
