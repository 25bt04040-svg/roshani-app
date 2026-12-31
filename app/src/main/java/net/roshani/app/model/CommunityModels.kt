package net.roshani.app.model

import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class UserProfile(
    val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val role: String = "student",
    val totalScore: Int = 0,
    val quizzesAttempted: Int = 0,
    @ServerTimestamp
    val createdAt: Date? = null
)

data class QuizQuestion(
    val questionText: String = "",
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int = 0
)

data class Quiz(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val questions: List<QuizQuestion> = emptyList()
)

data class QuizScore(
    val id: String = "",
    val quizId: String = "",
    val quizTitle: String = "",
    val studentUid: String = "",
    val studentName: String = "",
    val score: Int = 0,
    val maxScore: Int = 0,
    @ServerTimestamp
    val timestamp: Date? = null
)

data class ForumPost(
    val id: String = "",
    val authorUid: String = "",
    val authorName: String = "",
    val title: String = "",
    val content: String = "",
    val reportCount: Int = 0,
    val replyCount: Int = 0,
    @ServerTimestamp
    val createdAt: Date? = null
)

data class ForumReply(
    val id: String = "",
    val postId: String = "",
    val authorUid: String = "",
    val authorName: String = "",
    val content: String = "",
    @ServerTimestamp
    val createdAt: Date? = null
)
