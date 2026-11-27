package com.example.librarywidget.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.librarywidget.ui.components.ShelfBottomNavBar

@Composable
fun BottomNavigation(navHostController: NavHostController) {
    val backStackEntry by navHostController.currentBackStackEntryAsState()
    val current = backStackEntry?.destination

    val selectedTab = navItems.firstOrNull { item ->

        current?.hierarchy?.any { destination ->
            destination.hasRoute(item.dest::class)
        } == true

    }

    ShelfBottomNavBar(
        selectedTab = selectedTab?.dest,
        onTabSelected = {
            navHostController.navigate(it){
                popUpTo <Destination.Library>{
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        },
    )
}