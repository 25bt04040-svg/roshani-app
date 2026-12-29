package net.roshani.app.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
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

    private fun isOnline(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val activeNetwork = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}
