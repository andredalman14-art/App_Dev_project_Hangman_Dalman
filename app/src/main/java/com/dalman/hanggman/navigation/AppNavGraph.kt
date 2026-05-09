package com.dalman.hanggman.navigation

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dalman.hanggman.GameActivity
import com.dalman.hanggman.screen.CategoryScreen
import com.dalman.hanggman.screen.HangmanSplashScreen
import com.dalman.hanggman.screen.LoginScreen
import com.dalman.hanggman.screen.MenuScreen
import com.dalman.hanggman.screen.SettingScreen
import com.dalman.hanggman.screen.SignUpScreen
import kotlin.system.exitProcess

// ── Route constants ───────────────────────────────────────────────────────────
object Routes {
    const val SPLASH   = "splash"
    const val LOGIN    = "login"
    const val REGISTER = "register"
    const val HOME     = "home"
    const val CATEGORY = "category"
    const val SETTINGS = "settings"
}

// ── NavHost ───────────────────────────────────────────────────────────────────
@Composable
fun AppNavGraph(navController: NavHostController) {

    val context = LocalContext.current

    NavHost(
        navController    = navController,
        startDestination = Routes.SPLASH
    ) {

        // 0 ─ Splash Screen ────────────────────────────────────────────────────
        composable(Routes.SPLASH) {
            HangmanSplashScreen(
                onSplashFinished = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // 1 ─ Login Screen ─────────────────────────────────────────────────────
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }

        // 2 ─ Register / Sign Up Screen ────────────────────────────────────────
        composable(Routes.REGISTER) {
            SignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // 3 ─ Home / Menu Screen ───────────────────────────────────────────────
        composable(Routes.HOME) {
            MenuScreen(
                onPlayClick = {
                    navController.navigate(Routes.CATEGORY)
                },
                onSettingClick = {
                    navController.navigate(Routes.SETTINGS)
                },
                onQuitClick = {
                    navController.navigate(Routes.LOGIN)
                }
            )
        }

        // 4 ─ Category Screen ──────────────────────────────────────────────────
        composable(Routes.CATEGORY) {
            CategoryScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onAnimalsClick = {
                    val intent = Intent(context, GameActivity::class.java)
                    intent.putExtra("CATEGORY", "ANIMALS")
                    context.startActivity(intent)
                },
                onCountryClick = {
                    val intent = Intent(context, GameActivity::class.java)
                    intent.putExtra("CATEGORY", "COUNTRY")
                    context.startActivity(intent)
                },
                onFoodsClick = {
                    val intent = Intent(context, GameActivity::class.java)
                    intent.putExtra("CATEGORY", "FOOD")
                    context.startActivity(intent)
                }
            )
        }

        // 5 ─ Settings Screen ──────────────────────────────────────────────────
        // onDismiss → popBackStack() returns to whichever screen opened Settings
        composable(Routes.SETTINGS) {
            SettingScreen(
                onDismiss = {
                    navController.popBackStack()
                }
            )
        }
    }
}