package com.example.librarywidget.navigation

import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.R.id
import com.example.librarywidget.R

data class BottomNavItems(
    val title: String,
    val dest : Destination,
    val icon : Int
)

val navItems = listOf<BottomNavItems>(
    BottomNavItems(
        title = "Library",
        dest = Destination.Library,
        icon = R.drawable.baseline_book_24
    ),
    BottomNavItems(
        title = "Streak",
        dest = Destination.Streak,
        icon = R.drawable.baseline_local_fire_department_24
    ),
    BottomNavItems(
        title = "Growth",
        dest = Destination.Growth,
        icon = R.drawable.outline_bar_chart_24
    ),
    BottomNavItems(
        title = "Tips",
        dest = Destination.Tips,
        icon = R.drawable.outline_lightbulb_2_24
    )
)