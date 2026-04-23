package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.MetricSnapshot
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AddProgressState(
    val spend: String = "",
    val revenue: String = "",
    val installs: String = "",
    val conversions: String = "",

    val errors: Map<Field, String> = emptyMap(),
    val isSaved: Boolean = false
)

class AddProgressViewModel(
    private val repo: CampaignRepository
) : ViewModel() {

    private var campaignId: Long = 0L

    private val _state = MutableStateFlow(AddProgressState())
    val state: StateFlow<AddProgressState> = _state

    fun setCampaign(id: Long) {
        campaignId = id
    }

    fun update(block: AddProgressState.() -> AddProgressState) {
        val newState = _state.value.block()
        val newErrors = validate(newState)

        _state.value = newState.copy(errors = newErrors)
    }

    fun save() {
        val s = _state.value

        val errors = validate(s)
        if (errors.isNotEmpty()) {
            _state.value = s.copy(errors = errors)
            return
        }

        val spend = s.spend.toDouble()
        val revenue = s.revenue.toDoubleOrNull() ?: 0.0
        val installs = s.installs.toIntOrNull() ?: 0
        val conversions = s.conversions.toIntOrNull() ?: 0

        viewModelScope.launch {

            repo.addSnapshot(
                MetricSnapshot(
                    id = 0,
                    campaignId = campaignId,
                    spend = spend,
                    revenue = revenue,
                    installs = installs,
                    leads = 0,
                    conversions = conversions,
                    recordedAt = System.currentTimeMillis()
                )
            )

            _state.value = s.copy(isSaved = true, errors = emptyMap())
        }
    }

    fun consumeSaved() {
        _state.value = _state.value.copy(isSaved = false)
    }

    private fun validate(s: AddProgressState): Map<Field, String> {

        val errors = mutableMapOf<Field, String>()

        val spend = s.spend.toDoubleOrNull()
        val revenue = s.revenue.toDoubleOrNull()
        val installs = s.installs.toIntOrNull()
        val conversions = s.conversions.toIntOrNull()

        if (spend == null || spend <= 0) {
            errors[Field.SPEND] = "Must be > 0"
        }

        if (s.revenue.isNotBlank() && revenue == null) {
            errors[Field.REVENUE] = "Invalid number"
        }

        if (revenue != null && revenue < 0) {
            errors[Field.REVENUE] = "Can't be negative"
        }

        if (s.installs.isNotBlank()) {
            if (installs == null) {
                errors[Field.INSTALLS] = "Invalid number"
            } else if (installs < 0) {
                errors[Field.INSTALLS] = "Can't be negative"
            }
        }

        if (s.conversions.isNotBlank()) {
            if (conversions == null) {
                errors[Field.CONVERSIONS] = "Invalid number"
            } else if (conversions < 0) {
                errors[Field.CONVERSIONS] = "Can't be negative"
            }
        }

        if (installs != null && conversions != null && conversions > installs) {
            errors[Field.CONVERSIONS] = "Can't exceed installs"
        }

        return errors
    }
}