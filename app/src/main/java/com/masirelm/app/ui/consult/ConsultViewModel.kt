package com.masirelm.app.ui.consult

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

// ---------------------------------------------------------------
// این دو مقدار را از پنل Supabase بگیرید:
// Project Settings → API → Project URL  و  anon public key
// تا وقتی پر نشده‌اند اپ باز می‌شود، ولی فرم ارسال نمی‌شود.
// ---------------------------------------------------------------
private const val SUPABASE_URL = "https://YOUR_PROJECT.supabase.co"
private const val SUPABASE_ANON_KEY = "YOUR_ANON_KEY"

@Serializable
data class LeadInsert(
    val name: String?,
    val phone: String,
    val level: String?,
    val call_time: String?,
    val description: String?,
    val source: String = "android_app"
)

data class ConsultUiState(
    val name: String = "",
    val phone: String = "",
    val level: String = "",
    val callTime: String = "",
    val description: String = "",
    val loading: Boolean = false,
    val submitted: Boolean = false,
    val error: String? = null,
    val phoneError: String? = null
)

class ConsultViewModel : ViewModel() {

    private val supabase = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_ANON_KEY
    ) {
        install(Postgrest)
    }

    private val _uiState = MutableStateFlow(ConsultUiState())
    val uiState = _uiState.asStateFlow()

    fun updateName(v: String) = _uiState.update { it.copy(name = v) }
    fun updatePhone(v: String) = _uiState.update { it.copy(phone = v, phoneError = null) }
    fun updateLevel(v: String) = _uiState.update { it.copy(level = v) }
    fun updateCallTime(v: String) = _uiState.update { it.copy(callTime = v) }
    fun updateDescription(v: String) = _uiState.update { it.copy(description = v) }

    fun submit() {
        val state = _uiState.value

        if (state.phone.length < 10) {
            _uiState.update { it.copy(phoneError = "شماره تلفن معتبر نیست") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            try {
                supabase.postgrest["leads"].insert(
                    LeadInsert(
                        name = state.name.ifBlank { null },
                        phone = state.phone,
                        level = state.level.ifBlank { null },
                        call_time = state.callTime.ifBlank { null },
                        description = state.description.ifBlank { null }
                    )
                )
                _uiState.update { it.copy(submitted = true, loading = false) }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        loading = false,
                        error = "خطا در ارسال. اینترنت را بررسی کنید و دوباره تلاش کنید."
                    )
                }
            }
        }
    }
}
