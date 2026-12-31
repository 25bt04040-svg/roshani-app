package net.roshani.app.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import net.roshani.app.model.Inquiry

sealed class SubmitInquiryResult {
    data class Success(val isOnlineServerConfirmed: Boolean) : SubmitInquiryResult()
    data class Error(val message: String) : SubmitInquiryResult()
}

interface InquiryRepository {
    suspend fun submitInquiry(
        name: String,
        phone: String,
        email: String,
        subject: String,
        message: String,
        source: String
    ): SubmitInquiryResult

    fun getInquiriesFlow(): Flow<List<Inquiry>>
    suspend fun updateInquiryStatus(inquiryId: String, newStatus: String): Result<Boolean>
}

class FirebaseInquiryRepository(
    private val context: Context,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : InquiryRepository {

    override suspend fun submitInquiry(
        name: String,
        phone: String,
        email: String,
        subject: String,
        message: String,
        source: String
    ): SubmitInquiryResult {
        return try {
            val docRef = firestore.collection("inquiries").document()
            val isNetworkAvailable = isOnline(context)

            val inquiryMap = hashMapOf(
                "id" to docRef.id,
                "name" to name.trim(),
                "phone" to phone.trim(),
                "email" to email.trim(),
                "subject" to subject.trim(),
                "message" to message.trim(),
                "source" to source.trim(),
                "status" to "new",
                "createdAt" to FieldValue.serverTimestamp()
            )

            docRef.set(inquiryMap).await()
            SubmitInquiryResult.Success(isOnlineServerConfirmed = isNetworkAvailable)
        } catch (e: Exception) {
            SubmitInquiryResult.Error(e.localizedMessage ?: "Failed to submit inquiry. Please try again.")
        }
    }

    override fun getInquiriesFlow(): Flow<List<Inquiry>> = callbackFlow {
        val listenerRegistration = firestore.collection("inquiries")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val inquiries = snapshot?.documents?.mapNotNull { doc ->
                    try {
                        doc.toObject(Inquiry::class.java)
                    } catch (e: Exception) {
                        null
                    }
                } ?: emptyList()
                trySend(inquiries)
            }
        awaitClose { listenerRegistration.remove() }
    }

    override suspend fun updateInquiryStatus(inquiryId: String, newStatus: String): Result<Boolean> {
        return try {
            firestore.collection("inquiries").document(inquiryId)
                .update("status", newStatus)
                .await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun isOnline(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}
