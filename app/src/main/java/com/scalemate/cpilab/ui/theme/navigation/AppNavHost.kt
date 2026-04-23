package com.scalemate.cpilab.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.scalemate.cpilab.ui.theme.screen.AddCampaignScreen
import com.scalemate.cpilab.ui.theme.screen.AddProgressScreen
import com.scalemate.cpilab.ui.theme.screen.CampaignDetailsScreen
import com.scalemate.cpilab.ui.theme.screen.HomeScreen
import com.scalemate.cpilab.ui.theme.screen.SettingsScreen
import com.scalemate.cpilab.ui.theme.screen.SplashScreen
import com.scalemate.cpilab.ui.theme.screen.StatsScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Splash
    ) {

        composable<Route.Splash> {
            SplashScreen(
                onFinish = {
                    navController.navigate(Route.Home) {
                        popUpTo(Route.Splash) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<Route.Home> {
            HomeScreen(
                onAdd = { navController.navigate(Route.AddCampaign) },
                onStats = { navController.navigate(Route.Stats) },
                onSettings = { navController.navigate(Route.Settings) },
                onOpenDetails = { id ->
                    navController.navigate(Route.CampaignDetails(id))
                },
            )
        }

        composable<Route.Settings> {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable<Route.AddCampaign> {
            AddCampaignScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable<Route.AddProgress> { entry ->

            val route = entry.toRoute<Route.AddProgress>()

            AddProgressScreen(
                campaignId = route.id,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Route.EditCampaign> { entry ->

            val route = entry.toRoute<Route.EditCampaign>()

            AddCampaignScreen(
                editId = route.id,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Route.CampaignDetails> { entry ->
            val route = entry.toRoute<Route.CampaignDetails>()

            CampaignDetailsScreen(
                id = route.id,
                onBack = { navController.popBackStack() },
                onAddProgress = { campaignId ->
                    navController.navigate(Route.AddProgress(campaignId))
                },
                onDeletedGoHome = {
                    navController.navigate(Route.Home) {
                        popUpTo(Route.Home) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onEdit = { id ->
                    navController.navigate(Route.EditCampaign(id))
                }
            )
        }

        composable<Route.Stats> {
            StatsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}