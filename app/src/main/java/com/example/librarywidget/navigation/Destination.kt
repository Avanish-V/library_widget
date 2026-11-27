package com.example.librarywidget.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination{
    @Serializable
    data object Library: Destination

    @Serializable
    data object Streak: Destination

    @Serializable
    data object Growth: Destination

    @Serializable
    data object Tips: Destination
}


