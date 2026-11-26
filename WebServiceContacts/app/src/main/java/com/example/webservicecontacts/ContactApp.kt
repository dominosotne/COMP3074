package com.example.webservicecontacts

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.webservicecontacts.ui.ContactDetailsScreen
import com.example.webservicecontacts.ui.ContactListScreen

@Composable
fun ContactApp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "contacts") {
        composable("contacts") {
            ContactListScreen(onContactClick = { id ->
                navController.navigate("details/$id") { launchSingleTop = true }
            })
        }
        composable("details/{userId}", arguments = listOf(navArgument("userId") { type = NavType.IntType })) { entry ->
            ContactDetailsScreen(
                userId = entry.arguments?.getInt("userId"),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
