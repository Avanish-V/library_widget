package com.example.librarywidget.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ShelfPrimary = Color(0xFFF5B544)
val ShelfOnPrimary = Color(0xFF0B1322)
val ShelfPrimaryContainer = Color(0xFF2B2616)
val ShelfOnPrimaryContainer = Color(0xFFF5B544)

val ShelfSecondary = Color(0xFF7FC4F5)
val ShelfOnSecondary = Color(0xFF0B1322)
val ShelfSecondaryContainer = Color(0xFF1B2F4D)
val ShelfOnSecondaryContainer = Color(0xFF7FC4F5)

val ShelfTertiary = Color(0xFF7FD8A4)
val ShelfOnTertiary = Color(0xFF0B1322)
val ShelfTertiaryContainer = Color(0xFF14301F)
val ShelfOnTertiaryContainer = Color(0xFF7FD8A4)

val ShelfError = Color(0xFFF28B7A)
val ShelfOnError = Color(0xFF0B1322)
val ShelfErrorContainer = Color(0xFF3A1F1B)
val ShelfOnErrorContainer = Color(0xFFF28B7A)

val ShelfBackground = Color(0xFF0E1626)
val ShelfOnBackground = Color(0xFFF2F4F8)
val ShelfSurface = Color(0xFF0E1626)
val ShelfOnSurface = Color(0xFFF2F4F8)
val ShelfOnSurfaceVariant = Color(0xFFC5D1E5)

val ShelfSurfaceContainerLowest = Color(0xFF0A1220)
val ShelfSurfaceContainerLow = Color(0xFF131F36)
val ShelfSurfaceContainer = Color(0xFF17233A)
val ShelfSurfaceContainerHigh = Color(0xFF1B2A47)
val ShelfSurfaceContainerHighest = Color(0xFF1E2D49)

val ShelfOutline = Color(0xFF5A6F94)
val ShelfOutlineVariant = Color(0xFF243556)

val ShelfInverseSurface = Color(0xFFF6F3EA)
val ShelfInverseOnSurface = Color(0xFF1B1F2A)
val ShelfScrim = Color(0xFF000000)

val ShelfTextMuted = Color(0xFF9FB0CC)
val ShelfTextDim = Color(0xFF6E80A0)

val HeatLevel0 = Color(0xFF17233A)
val HeatLevel1 = Color(0xFF7A5A1C)
val HeatLevel2 = Color(0xFFB98524)
val HeatLevel3 = Color(0xFFF5B544)

val BarGoalMet = Color(0xFFF5B544)
val BarBelowGoal = Color(0xFF5B7FBF)
val GoalLineColor = Color(0xFF6E80A0)

val BookCoral = Color(0xFFF28B7A)
val BookBlue = Color(0xFF7BA3F5)
val BookMint = Color(0xFF7FD8A4)
val BookLilac = Color(0xFFC0A0F5)
val BookAmber = Color(0xFFF5B544)
val BookTeal = Color(0xFF5ADBD0)
val BookPink = Color(0xFFF5A8C0)
val BookOlive = Color(0xFFA8C97F)
val BookSand = Color(0xFFF2C98A)
val BookSky = Color(0xFF8FB4D9)
val BookRose = Color(0xFFE6A0A0)
val BookSeafoam = Color(0xFF9FD6C2)

val ColorScheme.textMuted: Color
    @Composable get() = ShelfTextMuted

val ColorScheme.textDim: Color
    @Composable get() = ShelfTextDim

val ColorScheme.heatLevel0: Color
    @Composable get() = HeatLevel0

val ColorScheme.heatLevel1: Color
    @Composable get() = HeatLevel1

val ColorScheme.heatLevel2: Color
    @Composable get() = HeatLevel2

val ColorScheme.heatLevel3: Color
    @Composable get() = HeatLevel3

val ColorScheme.barGoalMet: Color
    @Composable get() = BarGoalMet

val ColorScheme.barBelowGoal: Color
    @Composable get() = BarBelowGoal

val ColorScheme.goalLine: Color
    @Composable get() = GoalLineColor
