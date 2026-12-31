package net.roshani.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import net.roshani.app.model.Inquiry
import net.roshani.app.repository.AuthRepository
import net.roshani.app.repository.AuthResult
import net.roshani.app.repository.FirebaseAuthRepository
import net.roshani.app.repository.FirebaseInquiryRepository
import net.roshani.app.repository.InquiryRepository

data class AdminUiState(
    val currentUser: FirebaseUser? = null,
    val isAdmin: Boolean = false,
    val isLoading: Boolean = false,
    val authError: String? = null,
    val inquiries: List<Inquiry> = emptyList(),
    val statusFilter: String = "All",
    val actionMessage: String? = null
)

class AdminViewModel(
    application: Application,
    private val authRepository: AuthRepository = FirebaseAuthRepository(),
    private val inquiryRepository: InquiryRepository = FirebaseInquiryRepository(application)
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(AdminUiState())
    val uiState: StateFlow<AdminUiState> = _uiState.asStateFlow()

    init {
        checkCurrentAuthStatus()
        observeInquiries()
    }

    private fun checkCurrentAuthStatus() {
        val user = authRepository.getCurrentUser()
        if (user != null) {
            viewModelScope.launch {
                val isAdmin = authRepository.checkIsAdmin(user.uid)
                _uiState.update { it.copy(currentUser = user, isAdmin = isAdmin) }
            }
        }
    }

    private fun observeInquiries() {
        viewModelScope.launch {
            inquiryRepository.getInquiriesFlow().collect { inquiryList ->
                _uiState.update { it.copy(inquiries = inquiryList) }
            }
        }
    }

    fun signInStaff(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            _uiState.update { it.copy(authError = "Please enter staff email and password.") }
            return
        }

        _uiState.update { it.copy(isLoading = true, authError = null) }

        viewModelScope.launch {
            when (val result = authRepository.signIn(email, pass)) {
                is AuthResult.Success -> {
                    if (result.isAdmin) {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                currentUser = result.user,
                                isAdmin = true,
                                authError = null
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                currentUser = result.user,
                                isAdmin = false,
                                authError = "Access denied: Account is not registered as Admin (document missing in admins/{uid})."
                            )
                        }
                    }
                }
                is AuthResult.Error -> {
                    _uiState.update {
                        it.copy(isLoading = false, authError = result.message)
                    }
                }
            }
        }
    }

    fun setFilter(filter: String) {
        _uiState.update { it.copy(statusFilter = filter) }
    }

    fun updateInquiryStatus(inquiryId: String, newStatus: String) {
        viewModelScope.launch {
            inquiryRepository.updateInquiryStatus(inquiryId, newStatus)
                .onSuccess {
                    _uiState.update { it.copy(actionMessage = "Status updated to '$newStatus'") }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(actionMessage = "Failed: ${error.localizedMessage}") }
                }
        }
    }

    fun clearActionMessage() {
        _uiState.update { it.copy(actionMessage = null) }
    }

    fun signOut() {
        authRepository.signOut()
        _uiState.update {
            AdminUiState()
        }
    }
}
