package com.scalemate.cpilab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.scalemate.cpilab.ui.theme.CpiLabTheme
import com.scalemate.cpilab.ui.theme.navigation.AppNavHost
import com.scalemate.cpilab.viewmodel.SettingsViewModel
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            CpiLabTheme {
                AppNavHost()
            }
        }
    }
}