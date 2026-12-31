package net.roshani.app.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

sealed class AuthResult {
    data class Success(val user: FirebaseUser, val isAdmin: Boolean) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

interface AuthRepository {
    fun getCurrentUser(): FirebaseUser?
    suspend fun checkIsAdmin(uid: String): Boolean
    suspend fun signIn(email: String, password: String): AuthResult
    suspend fun signUp(email: String, password: String, name: String): AuthResult
    fun signOut()
    suspend fun deleteAccount(): Result<Boolean>
}

class FirebaseAuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : AuthRepository {

    override fun getCurrentUser(): FirebaseUser? = auth.currentUser

    override suspend fun checkIsAdmin(uid: String): Boolean {
        return try {
            val doc = firestore.collection("admins").document(uid).get().await()
            doc.exists()
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun signIn(email: String, password: String): AuthResult {
        return try {
            val result = auth.signInWithEmailAndPassword(email.trim(), password.trim()).await()
            val user = result.user ?: return AuthResult.Error("Sign in failed. User not found.")
            val isAdmin = checkIsAdmin(user.uid)
            AuthResult.Success(user, isAdmin)
        } catch (e: Exception) {
            AuthResult.Error(e.localizedMessage ?: "Invalid email or password.")
        }
    }

    override suspend fun signUp(email: String, password: String, name: String): AuthResult {
        return try {
            val result = auth.createUserWithEmailAndPassword(email.trim(), password.trim()).await()
            val user = result.user ?: return AuthResult.Error("Registration failed.")

            // Create user profile in Firestore
            val userProfile = hashMapOf(
                "uid" to user.uid,
                "email" to email.trim(),
                "displayName" to name.trim(),
                "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
            )
            firestore.collection("users").document(user.uid).set(userProfile).await()

            val isAdmin = checkIsAdmin(user.uid)
            AuthResult.Success(user, isAdmin)
        } catch (e: Exception) {
            AuthResult.Error(e.localizedMessage ?: "Registration failed.")
        }
    }

    override fun signOut() {
        auth.signOut()
    }

    override suspend fun deleteAccount(): Result<Boolean> {
        return try {
            val user = auth.currentUser ?: return Result.failure(Exception("No user logged in"))
            val uid = user.uid
            // Delete user profile document
            firestore.collection("users").document(uid).delete().await()
            user.delete().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
