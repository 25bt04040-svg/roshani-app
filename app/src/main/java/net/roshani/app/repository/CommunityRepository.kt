package net.roshani.app.repository

import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import net.roshani.app.model.*

interface CommunityRepository {
    fun getQuizzesFlow(): Flow<List<Quiz>>
    fun getLeaderboardFlow(): Flow<List<QuizScore>>
    fun getForumPostsFlow(): Flow<List<ForumPost>>
    fun getRepliesFlow(postId: String): Flow<List<ForumReply>>

    suspend fun saveQuizScore(score: QuizScore): Result<Boolean>
    suspend fun createForumPost(post: ForumPost): Result<Boolean>
    suspend fun addReply(reply: ForumReply): Result<Boolean>
    suspend fun reportPost(postId: String): Result<Boolean>
    suspend fun deletePost(postId: String): Result<Boolean>
    suspend fun saveQuiz(quiz: Quiz): Result<Boolean>
}

class FirebaseCommunityRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : CommunityRepository {

    override fun getQuizzesFlow(): Flow<List<Quiz>> = callbackFlow {
        val listener = firestore.collection("quizzes").addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val list = snapshot?.documents?.mapNotNull { it.toObject(Quiz::class.java) } ?: emptyList()
            trySend(list)
        }
        awaitClose { listener.remove() }
    }

    override fun getLeaderboardFlow(): Flow<List<QuizScore>> = callbackFlow {
        val listener = firestore.collection("scores")
            .orderBy("score", Query.Direction.DESCENDING)
            .limit(50)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents?.mapNotNull { it.toObject(QuizScore::class.java) } ?: emptyList()
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override fun getForumPostsFlow(): Flow<List<ForumPost>> = callbackFlow {
        val listener = firestore.collection("posts")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents?.mapNotNull { it.toObject(ForumPost::class.java) } ?: emptyList()
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override fun getRepliesFlow(postId: String): Flow<List<ForumReply>> = callbackFlow {
        val listener = firestore.collection("posts").document(postId).collection("replies")
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents?.mapNotNull { it.toObject(ForumReply::class.java) } ?: emptyList()
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun saveQuizScore(score: QuizScore): Result<Boolean> {
        return try {
            val ref = firestore.collection("scores").document()
            val scoreData = hashMapOf(
                "id" to ref.id,
                "quizId" to score.quizId,
                "quizTitle" to score.quizTitle,
                "studentUid" to score.studentUid,
                "studentName" to score.studentName,
                "score" to score.score,
                "maxScore" to score.maxScore,
                "timestamp" to FieldValue.serverTimestamp()
            )
            ref.set(scoreData).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createForumPost(post: ForumPost): Result<Boolean> {
        return try {
            val ref = firestore.collection("posts").document()
            val postData = hashMapOf(
                "id" to ref.id,
                "authorUid" to post.authorUid,
                "authorName" to post.authorName,
                "title" to post.title.trim(),
                "content" to post.content.trim(),
                "reportCount" to 0,
                "replyCount" to 0,
                "createdAt" to FieldValue.serverTimestamp()
            )
            ref.set(postData).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addReply(reply: ForumReply): Result<Boolean> {
        return try {
            val postRef = firestore.collection("posts").document(reply.postId)
            val replyRef = postRef.collection("replies").document()

            val replyData = hashMapOf(
                "id" to replyRef.id,
                "postId" to reply.postId,
                "authorUid" to reply.authorUid,
                "authorName" to reply.authorName,
                "content" to reply.content.trim(),
                "createdAt" to FieldValue.serverTimestamp()
            )

            firestore.runTransaction { transaction ->
                transaction.set(replyRef, replyData)
                transaction.update(postRef, "replyCount", FieldValue.increment(1))
            }.await()

            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun reportPost(postId: String): Result<Boolean> {
        return try {
            firestore.collection("posts").document(postId)
                .update("reportCount", FieldValue.increment(1))
                .await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deletePost(postId: String): Result<Boolean> {
        return try {
            firestore.collection("posts").document(postId).delete().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun saveQuiz(quiz: Quiz): Result<Boolean> {
        return try {
            val ref = if (quiz.id.isBlank()) firestore.collection("quizzes").document() else firestore.collection("quizzes").document(quiz.id)
            ref.set(quiz.copy(id = ref.id)).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
