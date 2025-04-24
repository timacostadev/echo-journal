package com.acostim.echojournal

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.acostim.echojournal.presentation.theme.EchojournalTheme
import com.acostim.echojournal.utils.LAUNCH_VIA_WIDGET

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT)
        )

        val isOpenedViaWidget = intent.getBooleanExtra(LAUNCH_VIA_WIDGET, false)

        println("TIMM $isOpenedViaWidget")

        setContent {
            EchojournalTheme {
                EchoJournalApp(
                    modifier = Modifier.fillMaxSize(),
                    isOpenedViaWidget = isOpenedViaWidget
                )
            }
        }
    }
}

