package com.julian.fastfoodbeta.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.julian.fastfoodbeta.data.AuthManager
import com.julian.fastfoodbeta.data.RestaurantRepository
import com.julian.fastfoodbeta.ui.screens.HomeScreen
import com.julian.fastfoodbeta.ui.screens.LoginScreen
import com.julian.fastfoodbeta.ui.screens.RegisterScreen
import com.julian.fastfoodbeta.ui.screens.SplashScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    authManager: AuthManager
) {
    val restaurants = remember { RestaurantRepository.restaurants }

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                isLoggedIn = authManager.isLoggedIn(),
                onFinished = { nextRoute ->
                    navController.navigate(nextRoute) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginClick = { email, password ->
                    if (email.isBlank() || password.isBlank()) {
                        return@LoginScreen
                    }

                    if (authManager.login(email, password)) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterClick = { name, email, password ->
                    if (name.isBlank() || email.isBlank() || password.isBlank()) {
                        return@RegisterScreen
                    }

                    if (authManager.registerUser(name, email, password)) {
                        authManager.login(email, password)
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Home.route) {
            val currentUser = authManager.getCurrentUser()
            HomeScreen(
                userName = currentUser?.name ?: "Usuario",
                restaurants = restaurants,
                onLogoutClick = {
                    authManager.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

