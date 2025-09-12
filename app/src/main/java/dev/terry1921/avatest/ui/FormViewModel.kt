package dev.terry1921.avatest.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.terry1921.avatest.domain.model.CostumerField
import dev.terry1921.avatest.domain.model.FieldType
import dev.terry1921.avatest.domain.usecase.GetCostumerFieldsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormViewModel @Inject constructor(
    private val getFieldsUseCase: GetCostumerFieldsUseCase
) : ViewModel() {

    private val _fields = MutableStateFlow<List<CostumerField>>(emptyList())
    val fields: StateFlow<List<CostumerField>> = _fields.asStateFlow()

    private val _state = MutableStateFlow<Map<String, CostumerFieldState>>(emptyMap())
    val state: StateFlow<Map<String, CostumerFieldState>> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getFieldsUseCase().collect { list ->
                _fields.value = list
                _state.update { currentState ->
                    val mutable = currentState.toMutableMap()
                    list.forEach { field -> mutable.putIfAbsent(field.title, CostumerFieldState()) }
                    mutable
                }
            }
        }
    }

    fun onSubmit(): Boolean {
        var hasError = false
        val updated = _state.value.toMutableMap()
        _fields.value.forEach { field ->
            val current = updated[field.title] ?: CostumerFieldState()
            val error = validate(field, current.value)
            if (error != null) {
                hasError = true
            }
            updated[field.title] = current.copy(error = error)
        }
        _state.value = updated
        return !hasError
    }

    fun onValueChange(field: CostumerField, value: String) {
        _state.update { currentState ->
            val error = validate(field, value)
            currentState.toMutableMap().apply {
                this[field.title] = CostumerFieldState(value, error)
            }
        }
    }

    private fun validate(field: CostumerField, value: String): String? {
        if (field.req && value.isBlank()) {
            return "This field is required"
        }
        field.maxLength?.let {
            if (value.length > it) {
                return "Maximum length is $it"
            }
        }
        if (field.title.lowercase() == "email" && value.isNotBlank() && !EMAIL_PATTERN.matches(value)) {
            return "Invalid email address"
        }
        field.regex?.let {
            if (it.isNotBlank() && !Regex(it).matches(value)) {
                return "Invalid format"
            }
        }
        when (field.type) {
            is FieldType.Select -> {
                if (field.type.options.isNotEmpty() && value !in field.type.options) {
                    return "Invalid option"
                }
            }

            is FieldType.Checkbox -> {
                if (value.lowercase() !in listOf("true", "false", "1", "0")) {
                    return "Invalid value for checkbox"
                }
            }

            else -> {
                // No additional validation for other types
            }
        }
        return null
    }

    companion object {
        val EMAIL_PATTERN = Regex("^[A-Za-z](.*)([@]{1})(.+)(\\.)(.+)")
    }
}

data class CostumerFieldState(
    val value: String = "",
    val error: String? = null
)