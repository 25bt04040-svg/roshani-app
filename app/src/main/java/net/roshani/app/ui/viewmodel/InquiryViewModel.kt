package net.roshani.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.roshani.app.repository.FirebaseInquiryRepository
import net.roshani.app.repository.InquiryRepository
import net.roshani.app.repository.SubmitInquiryResult

data class InquiryFormState(
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val subject: String = "General Inquiry",
    val message: String = "",
    val isLoading: Boolean = false,
    val isSubmitted: Boolean = false,
    val isOfflineSaved: Boolean = false,
    val errorMessage: String? = null,
    val nameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null
)

class InquiryViewModel(
    application: Application,
    private val repository: InquiryRepository = FirebaseInquiryRepository(application)
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(InquiryFormState())
    val uiState: StateFlow<InquiryFormState> = _uiState.asStateFlow()

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(fullName = name, nameError = null, errorMessage = null) }
    }

    fun onPhoneChanged(phone: String) {
        _uiState.update { it.copy(phone = phone, phoneError = null, errorMessage = null) }
    }

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email, emailError = null, errorMessage = null) }
    }

    fun onSubjectChanged(subject: String) {
        _uiState.update { it.copy(subject = subject, errorMessage = null) }
    }

    fun onMessageChanged(message: String) {
        _uiState.update { it.copy(message = message, errorMessage = null) }
    }

    fun resetState(newSubject: String = "General Inquiry") {
        _uiState.update {
            InquiryFormState(subject = newSubject)
        }
    }

    fun submitInquiry(source: String) {
        val currentState = _uiState.value

        // Block double taps if already loading
        if (currentState.isLoading) return

        // Perform Validation
        var hasError = false
        var nameErr: String? = null
        var phoneErr: String? = null
        var emailErr: String? = null

        val nameTrimmed = currentState.fullName.trim()
        if (nameTrimmed.isBlank()) {
            nameErr = "Please enter your full name."
            hasError = true
        } else if (nameTrimmed.length < 2) {
            nameErr = "Name must be at least 2 characters."
            hasError = true
        }

        val phoneTrimmed = currentState.phone.trim()
        val digitsOnly = phoneTrimmed.filter { it.isDigit() }
        if (phoneTrimmed.isBlank()) {
            phoneErr = "Please enter your mobile phone number."
            hasError = true
        } else if (digitsOnly.length < 10) {
            phoneErr = "Please enter a valid 10-digit mobile number."
            hasError = true
        }

        val emailTrimmed = currentState.email.trim()
        val emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$".toRegex()
        if (emailTrimmed.isNotEmpty() && !emailTrimmed.matches(emailRegex)) {
            emailErr = "Please enter a valid email address."
            hasError = true
        }

        if (hasError) {
            _uiState.update {
                it.copy(
                    nameError = nameErr,
                    phoneError = phoneErr,
                    emailError = emailErr
                )
            }
            return
        }

        // Set Loading State
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            when (val result = repository.submitInquiry(
                name = currentState.fullName,
                phone = currentState.phone,
                email = currentState.email,
                subject = currentState.subject,
                message = currentState.message,
                source = source
            )) {
                is SubmitInquiryResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSubmitted = true,
                            isOfflineSaved = !result.isOnlineServerConfirmed,
                            errorMessage = null
                        )
                    }
                }
                is SubmitInquiryResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }
            }
        }
    }
}
