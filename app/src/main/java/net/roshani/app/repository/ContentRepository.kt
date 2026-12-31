package net.roshani.app.repository

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import net.roshani.app.model.*

interface ContentRepository {
    fun getCoursesFlow(): Flow<List<Course>>
    fun getSoftwareFlow(): Flow<List<SoftwareItem>>
    fun getServicesFlow(): Flow<List<ConsultancyService>>
    fun getFaqsFlow(): Flow<List<FaqItem>>
    fun getLeadershipFlow(): Flow<List<Leader>>
    fun getTestimonialsFlow(): Flow<List<Testimonial>>

    suspend fun seedInitialData(): Result<Boolean>
    suspend fun saveCourse(course: Course): Result<Boolean>
    suspend fun deleteCourse(courseId: String): Result<Boolean>
    suspend fun saveFaq(faq: FaqItem): Result<Boolean>
    suspend fun deleteFaq(faqId: String): Result<Boolean>
}

class FirebaseContentRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : ContentRepository {

    override fun getCoursesFlow(): Flow<List<Course>> = callbackFlow {
        val listener = firestore.collection("courses").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.courses)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(Course::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.courses else list)
        }
        awaitClose { listener.remove() }
    }

    override fun getSoftwareFlow(): Flow<List<SoftwareItem>> = callbackFlow {
        val listener = firestore.collection("software").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.softwareCatalog)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(SoftwareItem::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.softwareCatalog else list)
        }
        awaitClose { listener.remove() }
    }

    override fun getServicesFlow(): Flow<List<ConsultancyService>> = callbackFlow {
        val listener = firestore.collection("services").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.consultancyServices)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(ConsultancyService::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.consultancyServices else list)
        }
        awaitClose { listener.remove() }
    }

    override fun getFaqsFlow(): Flow<List<FaqItem>> = callbackFlow {
        val listener = firestore.collection("faqs").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.faqs)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(FaqItem::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.faqs else list)
        }
        awaitClose { listener.remove() }
    }

    override fun getLeadershipFlow(): Flow<List<Leader>> = callbackFlow {
        val listener = firestore.collection("leadership").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.leadership)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(Leader::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.leadership else list)
        }
        awaitClose { listener.remove() }
    }

    override fun getTestimonialsFlow(): Flow<List<Testimonial>> = callbackFlow {
        val listener = firestore.collection("testimonials").addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null || snapshot.isEmpty) {
                trySend(RoshaniData.testimonials)
                return@addSnapshotListener
            }
            val list = snapshot.documents.mapNotNull { it.toObject(Testimonial::class.java) }
            trySend(if (list.isEmpty()) RoshaniData.testimonials else list)
        }
        awaitClose { listener.remove() }
    }

    override suspend fun seedInitialData(): Result<Boolean> {
        return try {
            val batch = firestore.batch()

            RoshaniData.courses.forEach { course ->
                val ref = firestore.collection("courses").document(course.id.ifBlank { firestore.collection("courses").document().id })
                batch.set(ref, course.copy(id = ref.id))
            }

            RoshaniData.softwareCatalog.forEach { sw ->
                val ref = firestore.collection("software").document(sw.id.ifBlank { firestore.collection("software").document().id })
                batch.set(ref, sw.copy(id = ref.id))
            }

            RoshaniData.consultancyServices.forEach { service ->
                val ref = firestore.collection("services").document(service.id.ifBlank { firestore.collection("services").document().id })
                batch.set(ref, service.copy(id = ref.id))
            }

            RoshaniData.faqs.forEach { faq ->
                val ref = firestore.collection("faqs").document(faq.id.ifBlank { firestore.collection("faqs").document().id })
                batch.set(ref, faq.copy(id = ref.id))
            }

            RoshaniData.leadership.forEach { leader ->
                val ref = firestore.collection("leadership").document()
                batch.set(ref, leader)
            }

            RoshaniData.testimonials.forEach { t ->
                val ref = firestore.collection("testimonials").document()
                batch.set(ref, t)
            }

            batch.commit().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun saveCourse(course: Course): Result<Boolean> {
        return try {
            val ref = if (course.id.isBlank()) {
                firestore.collection("courses").document()
            } else {
                firestore.collection("courses").document(course.id)
            }
            val courseToSave = course.copy(id = ref.id)
            ref.set(courseToSave).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteCourse(courseId: String): Result<Boolean> {
        return try {
            firestore.collection("courses").document(courseId).delete().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun saveFaq(faq: FaqItem): Result<Boolean> {
        return try {
            val ref = if (faq.id.isBlank()) {
                firestore.collection("faqs").document()
            } else {
                firestore.collection("faqs").document(faq.id)
            }
            val faqToSave = faq.copy(id = ref.id)
            ref.set(faqToSave).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteFaq(faqId: String): Result<Boolean> {
        return try {
            firestore.collection("faqs").document(faqId).delete().await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
