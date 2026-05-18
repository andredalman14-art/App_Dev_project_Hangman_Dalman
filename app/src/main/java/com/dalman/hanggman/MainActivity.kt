package com.dalman.hanggman

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.dalman.hanggman.ui.theme.HanggmanTheme
import com.dalman.hanggman.navigation.AppNavGraph
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

/**
 * The main entry point of the application.
 * This Activity handles the initial system splash screen and sets up the navigation graph.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // --- System Splash Screen Logic ---
        
        // Initializes the SplashScreen API to handle the system-level splash screen
        val splashScreen = installSplashScreen()

        // Variable to control how long the system splash stays visible
        var keepSplashScreen = true
        
        // Tells the system to keep the splash screen on screen as long as keepSplashScreen is true
        splashScreen.setKeepOnScreenCondition { keepSplashScreen }
        
        // Delay logic: After 3 seconds (3000ms), sets keepSplashScreen to false to dismiss the system splash
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            keepSplashScreen = false
        }, 3000L)

        // --- Custom Exit Animation ---
        
        // Defines a professional fade-out and scale-up transition when the system splash dismisses
        splashScreen.setOnExitAnimationListener { splashScreenView ->
            splashScreenView.view.animate()
                .alpha(0f)          // Fades to transparent
                .scaleX(1.3f)       // Scales horizontally by 30%
                .scaleY(1.3f)       // Scales vertically by 30%
                .setDuration(500L)  // Animation takes 500ms
                .withEndAction { splashScreenView.remove() } // Cleanup after animation
                .start()
        }

        super.onCreate(savedInstanceState)
        
        // Enables edge-to-edge drawing so content goes behind status and navigation bars
        enableEdgeToEdge()
        
        setContent {
            // Apply the application theme
            HanggmanTheme {
                // Main surface container that fills the entire screen
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Initialize the navigation controller to manage screen transitions
                    val navController = rememberNavController()
                    // Set up the app's navigation graph
                    AppNavGraph(navController = navController)
                }
            }
        }
    }
}
