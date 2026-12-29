package net.roshani.app.model

import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Inquiry(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val subject: String = "",
    val message: String = "",
    val source: String = "App",
    val status: String = "new",
    @ServerTimestamp
    val createdAt: Date? = null
)
