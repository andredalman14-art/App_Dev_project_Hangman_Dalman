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

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val CATEGORY = "category"
    const val SETTINGS = "settings"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        // App starts on splash, then moves to login.
        composable(Routes.SPLASH) {
            HangmanSplashScreen(
                onSplashFinished = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        // Successful authentication opens the main menu.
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

        // New users create an account, then return to login.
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

        // The menu branches to category selection, settings, or logout.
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

        // Category selection starts the game with the chosen word group.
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

        composable(Routes.SETTINGS) {
            SettingScreen(
                onDismiss = {
                    navController.popBackStack()
                }
            )
        }
    }
}
