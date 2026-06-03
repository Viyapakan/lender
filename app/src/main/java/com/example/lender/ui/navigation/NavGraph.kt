package com.example.lender.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lender.screens.auth.RegistrationScreen
import com.example.lender.screens.auth.OTPScreen
import com.example.lender.screens.auth.LandingScreen
import com.example.lender.screens.auth.LoginScreen
import com.example.lender.screens.home.HomeScreen
import com.example.lender.screens.catalog.SubCategoryScreen
import com.example.lender.screens.catalog.CatalogScreen

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Login : Screen("login")
    object Registration : Screen("registration")
    object OTP : Screen("otp")
    object Home : Screen("home")
    object SubCategory : Screen("subcategory/{category}") {
        fun createRoute(category: String) = "subcategory/$category"
    }
    object Catalog : Screen("catalog/{category}/{subcategory}") {
        fun createRoute(category: String, subcategory: String) = "catalog/$category/$subcategory"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Landing.route
    ) {
        composable(Screen.Landing.route) {
            LandingScreen(
                onNavigateToLogin = { navController.navigate(Screen.Login.route) },
                onNavigateToRegister = { navController.navigate(Screen.Registration.route) }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Screen.Registration.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Registration.route) {
            RegistrationScreen(onNavigateToOTP = {
                navController.navigate(Screen.OTP.route)
            })
        }
        composable(Screen.OTP.route) {
            OTPScreen(onNavigateToHome = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Registration.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Home.route) {
            HomeScreen(onNavigateToSubCategory = { category ->
                navController.navigate(Screen.SubCategory.createRoute(category))
            })
        }
        composable(Screen.SubCategory.route) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            SubCategoryScreen(
                category = category,
                onNavigateToCatalog = { subCategory ->
                    navController.navigate(Screen.Catalog.createRoute(category, subCategory))
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Catalog.route) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val subcategory = backStackEntry.arguments?.getString("subcategory") ?: ""
            CatalogScreen(
                category = category,
                subcategory = subcategory,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
