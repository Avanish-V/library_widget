package com.example.librarywidget.model

import androidx.compose.ui.graphics.Color
import com.example.librarywidget.ui.theme.BookAmber
import com.example.librarywidget.ui.theme.BookBlue
import com.example.librarywidget.ui.theme.BookCoral
import com.example.librarywidget.ui.theme.BookLilac
import com.example.librarywidget.ui.theme.BookMint
import com.example.librarywidget.ui.theme.BookOlive
import com.example.librarywidget.ui.theme.BookPink
import com.example.librarywidget.ui.theme.BookRose
import com.example.librarywidget.ui.theme.BookSand
import com.example.librarywidget.ui.theme.BookSky
import com.example.librarywidget.ui.theme.BookTeal

enum class StorageType(val label: String, val badgeText: String) {
    LOCAL("Local PDF", "Local"),
    CLOUD("Cloud Forever", "Cloud")
}

data class Book(
    val id: String,
    val title: String,
    val type: String = "PDF",
    val coverColor: Color,
    val readPages: Int,
    val totalPages: Int,
    val isOnWidget: Boolean = false,
    val storageType: StorageType = StorageType.LOCAL,
    val fileUri: String? = null
) {
    val progressFraction: Float
        get() = if (totalPages > 0) (readPages.toFloat() / totalPages.toFloat()).coerceIn(0f, 1f) else 0f

    val progressPercentage: Int
        get() = (progressFraction * 100).toInt()

    val isFinished: Boolean
        get() = readPages >= totalPages && totalPages > 0

    val isInProgress: Boolean
        get() = readPages > 0 && readPages < totalPages

    val isNotStarted: Boolean
        get() = readPages == 0
}

enum class BookFilter(val label: String) {
    ALL("All"),
    IN_PROGRESS("In progress"),
    NOT_STARTED("Not started"),
    FINISHED("Finished")
}

val initialSampleBooks = listOf(
    Book(
        id = "1",
        title = "Quantitative Aptitude",
        type = "PDF",
        coverColor = BookCoral,
        readPages = 142,
        totalPages = 380,
        isOnWidget = true,
        storageType = StorageType.CLOUD
    ),
    Book(
        id = "2",
        title = "Indian Polity",
        type = "PDF",
        coverColor = BookBlue,
        readPages = 88,
        totalPages = 512,
        isOnWidget = false,
        storageType = StorageType.LOCAL
    ),
    Book(
        id = "3",
        title = "Data Structures",
        type = "PDF",
        coverColor = BookMint,
        readPages = 210,
        totalPages = 290,
        isOnWidget = false,
        storageType = StorageType.CLOUD
    ),
    Book(
        id = "4",
        title = "Verbal Ability",
        type = "PDF",
        coverColor = BookLilac,
        readPages = 0,
        totalPages = 240,
        isOnWidget = false,
        storageType = StorageType.LOCAL
    ),
    Book(
        id = "5",
        title = "General Knowledge",
        type = "PDF",
        coverColor = BookAmber,
        readPages = 350,
        totalPages = 350,
        isOnWidget = false,
        storageType = StorageType.CLOUD
    ),
    Book(
        id = "6",
        title = "Modern History",
        type = "PDF",
        coverColor = BookTeal,
        readPages = 45,
        totalPages = 180,
        isOnWidget = false,
        storageType = StorageType.LOCAL
    ),
    Book(
        id = "7",
        title = "Logical Reasoning",
        type = "PDF",
        coverColor = BookPink,
        readPages = 120,
        totalPages = 400,
        isOnWidget = false,
        storageType = StorageType.LOCAL
    ),
    Book(
        id = "8",
        title = "Environmental Science",
        type = "PDF",
        coverColor = BookOlive,
        readPages = 0,
        totalPages = 200,
        isOnWidget = false,
        storageType = StorageType.CLOUD
    ),
    Book(
        id = "9",
        title = "Physics Concepts",
        type = "PDF",
        coverColor = BookSand,
        readPages = 280,
        totalPages = 280,
        isOnWidget = false,
        storageType = StorageType.LOCAL
    ),
    Book(
        id = "10",
        title = "Economics Essentials",
        type = "PDF",
        coverColor = BookSky,
        readPages = 60,
        totalPages = 300,
        isOnWidget = false,
        storageType = StorageType.CLOUD
    )
)
