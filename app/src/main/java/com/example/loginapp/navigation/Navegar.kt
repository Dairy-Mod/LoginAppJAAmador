package com.example.loginapp.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.loginapp.screens.LoginScreen
import com.example.loginapp.screens.SignUpScreen

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
}

@Composable
fun AppNavegar() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(onLoginClick = { nav.navigate(Routes.SIGNUP) },
                onGoToSignUpText = { nav.navigate(Routes.SIGNUP) })
        }
        composable(Routes.SIGNUP) {
            SignUpScreen(onSignUpClick = {
                nav.popBackStack(route = Routes.LOGIN, inclusive = false)
            }, onBack = { nav.popBackStack() })
        }
    }
}
