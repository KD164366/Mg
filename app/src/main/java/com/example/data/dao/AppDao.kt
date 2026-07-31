package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserAccount
import com.example.data.model.UserProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // Users
    @Query("SELECT * FROM user_accounts ORDER BY loginTime DESC")
    fun getAllUserAccounts(): Flow<List<UserAccount>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserAccount(user: UserAccount)

    // PDFs
    @Query("SELECT * FROM pdf_lessons ORDER BY id ASC")
    fun getAllPdfLessons(): Flow<List<PdfLesson>>

    @Query("SELECT * FROM pdf_lessons WHERE gradeCategory = :grade ORDER BY id ASC")
    fun getPdfLessonsByGrade(grade: String): Flow<List<PdfLesson>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPdfLesson(pdfLesson: PdfLesson)

    @Delete
    suspend fun deletePdfLesson(pdfLesson: PdfLesson)

    @Query("DELETE FROM pdf_lessons WHERE id = :id")
    suspend fun deletePdfLessonById(id: Int)

    // MCQs
    @Query("SELECT * FROM mcq_questions ORDER BY setNumber ASC, id ASC")
    fun getAllMcqQuestions(): Flow<List<McqQuestion>>

    @Query("SELECT * FROM mcq_questions WHERE setNumber = :setNum ORDER BY id ASC")
    fun getMcqQuestionsBySet(setNum: Int): Flow<List<McqQuestion>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMcqQuestion(mcqQuestion: McqQuestion)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMcqQuestions(mcqQuestions: List<McqQuestion>)

    @Delete
    suspend fun deleteMcqQuestion(mcqQuestion: McqQuestion)

    // User Progress
    @Query("SELECT * FROM user_progress ORDER BY setNumber ASC")
    fun getAllUserProgress(): Flow<List<UserProgress>>

    @Query("SELECT * FROM user_progress WHERE setNumber = :setNum")
    suspend fun getUserProgressBySet(setNum: Int): UserProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProgress(progress: UserProgress)

    // Settings
    @Query("SELECT * FROM app_settings WHERE id = 1")
    fun getAppSettings(): Flow<AppSettings?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAppSettings(settings: AppSettings)
}
