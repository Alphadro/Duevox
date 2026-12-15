package com.appeks.duevox

import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.appeks.duevox.core.design.theme.AppTheme
import com.appeks.duevox.core.navigation.AppNavigation
import com.appeks.duevox.features.intro.IntroScreen
import com.appeks.duevox.features.splash.SplashScreen

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalFoundationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Draw into the camera cutout area instead of leaving a black strip there.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes = window.attributes.apply {
                layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }
        hideSystemBars()
        setContent {
            AppTheme {
                // Splash and intro are outside the NavHost, so they never enter the back stack.
                // TODO: the intro is shown on every launch until its "completed" state is
                //  persisted (out of scope for the UI milestone).
                var stage by rememberSaveable { mutableStateOf(LaunchStage.Splash) }
                when (stage) {
                    LaunchStage.Splash -> SplashScreen(onFinished = { stage = LaunchStage.Intro })
                    LaunchStage.Intro -> IntroScreen(
                        onFinished = { stage = LaunchStage.Main },
                        // TODO: wire the restore flow when it is part of the agreed scope.
                        onRestoreBackup = {},
                    )
                    LaunchStage.Main -> AppNavigation()
                }
            }
        }
    }

    /** The system restores the bars after dialogs, app switching, etc.; hide them again. */
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }

    /** Immersive full screen: a swipe from the edge shows the bars only temporarily. */
    private fun hideSystemBars() {
        WindowCompat.getInsetsController(window, window.decorView).apply {
            systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
    }
}

/** What the app shows at launch, in order. */
private enum class LaunchStage {
    Splash,
    Intro,
    Main,
}
