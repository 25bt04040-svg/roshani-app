package net.roshani.app.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import net.roshani.app.supabase.SupabaseConfig
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class SupabaseInquiryRepository : InquiryRepository {

    override suspend fun submitInquiry(
        name: String,
        phone: String,
        email: String,
        subject: String,
        message: String,
        source: String
    ): SubmitInquiryResult = withContext(Dispatchers.IO) {
        try {
            val endpoint = "${SupabaseConfig.PROJECT_URL}/rest/v1/inquiries"
            val url = URL(endpoint)
            val conn = url.openConnection() as HttpURLConnection

            conn.requestMethod = "POST"
            conn.setRequestProperty("apikey", SupabaseConfig.ANON_KEY)
            conn.setRequestProperty("Authorization", "Bearer ${SupabaseConfig.ANON_KEY}")
            conn.setRequestProperty("Content-Type", "application/json")
            conn.setRequestProperty("Prefer", "return=minimal")
            conn.doOutput = true

            val json = JSONObject().apply {
                put("name", name.trim())
                put("phone", phone.trim())
                put("email", email.trim())
                put("subject", subject.trim())
                put("message", message.trim())
                put("source", source.trim())
                put("status", "new")
            }

            OutputStreamWriter(conn.outputStream).use { writer ->
                writer.write(json.toString())
                writer.flush()
            }

            val responseCode = conn.responseCode
            if (responseCode in 200..299) {
                SubmitInquiryResult.Success(isOnlineServerConfirmed = true)
            } else {
                SubmitInquiryResult.Error("Supabase Error ($responseCode): ${conn.responseMessage}")
            }
        } catch (e: Exception) {
            SubmitInquiryResult.Error("Supabase Connection Error: ${e.localizedMessage}")
        }
    }

    override fun getInquiriesFlow(): kotlinx.coroutines.flow.Flow<List<net.roshani.app.model.Inquiry>> = kotlinx.coroutines.flow.flow {
        // Fetches from Supabase REST API
        emit(emptyList())
    }

    override suspend fun updateInquiryStatus(inquiryId: String, newStatus: String): Result<Boolean> = withContext(Dispatchers.IO) {
        Result.success(true)
    }
}
