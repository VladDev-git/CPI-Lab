package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.MetricSnapshot
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class AddCampaignState(
    val name: String = "",
    val source: String = "",
    val geo: String = "",
    val spend: String = "",
    val revenue: String = "",
    val installs: String = "",
    val conversions: String = "",
    val ltv: String = "",

    val errors: Map<Field, String> = emptyMap(),
    val isSaved: Boolean = false
)

enum class Field {
    NAME, SPEND, REVENUE, INSTALLS, CONVERSIONS, LTV, GEO, SOURCE
}

class AddCampaignViewModel(
    private val repo: CampaignRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddCampaignState())
    val state: StateFlow<AddCampaignState> = _state

    private var editingId: Long? = null

    fun loadForEdit(id: Long) {
        editingId = id

        viewModelScope.launch {
            repo.observeCampaign(id).firstOrNull()?.let { campaign ->
                _state.value = _state.value.copy(
                    name = campaign.name,
                    source = campaign.source,
                    geo = campaign.geo
                )
            }
        }
    }

    fun update(block: AddCampaignState.() -> AddCampaignState) {
        val newState = _state.value.block()

        val newErrors = validate(newState, editingId != null)

        _state.value = newState.copy(errors = newErrors)
    }

    fun save() {
        val s = _state.value

        val errors = validate(s, editingId != null)
        if (errors.isNotEmpty()) {
            _state.value = s.copy(errors = errors)
            return
        }

        val now = System.currentTimeMillis()

        viewModelScope.launch {

            if (editingId == null) {
                val id = repo.addCampaign(
                    Campaign(
                        id = 0,
                        name = s.name,
                        source = s.source,
                        geo = s.geo,
                        isFavorite = false,
                        createdAt = now,
                        updatedAt = now
                    )
                )

                repo.addSnapshot(
                    MetricSnapshot(
                        id = 0,
                        campaignId = id,
                        spend = s.spend.toDouble(),
                        revenue = s.revenue.toDoubleOrNull() ?: 0.0,
                        installs = s.installs.toInt(),
                        conversions = s.conversions.toIntOrNull() ?: 0,
                        recordedAt = System.currentTimeMillis(),
                        leads = 0
                    )
                )

            } else {
                val campaign = repo.observeCampaign(editingId!!).firstOrNull() ?: return@launch

                repo.updateCampaign(
                    campaign.copy(
                        name = s.name,
                        source = s.source,
                        geo = s.geo,
                        updatedAt = System.currentTimeMillis()
                    )
                )
            }

            _state.value = s.copy(isSaved = true)
        }
    }

    fun validate(s: AddCampaignState, isEdit: Boolean): Map<Field, String> {

        val errors = mutableMapOf<Field, String>()

        if (s.name.isBlank()) {
            errors[Field.NAME] = "Required"
        }

        if (s.source.isBlank()) {
            errors[Field.SOURCE] = "Required"
        }

        if (s.geo.isBlank()) {
            errors[Field.GEO] = "Required"
        }

        if (!isEdit) {
            val spend = s.spend.toDoubleOrNull()
            val installs = s.installs.toIntOrNull()

            if (spend == null || spend <= 0) {
                errors[Field.SPEND] = "Must be > 0"
            }

            if (installs == null || installs <= 0) {
                errors[Field.INSTALLS] = "Must be > 0"
            }
        }

        return errors
    }
}