package com.scalemate.cpilab.ui.theme.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {

    @Serializable
    data object Splash : Route

    @Serializable
    data object Home : Route

    @Serializable
    data object AddCampaign : Route

    @Serializable
    data class CampaignDetails(val id: Long) : Route

    @Serializable
    data class AddProgress(val id: Long) : Route

    @Serializable
    data class EditCampaign(val id: Long) : Route

    @Serializable
    data object Stats : Route

    @Serializable
    data object Settings : Route
}