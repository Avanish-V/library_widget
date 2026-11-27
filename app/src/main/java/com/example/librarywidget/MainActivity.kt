package com.example.librarywidget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.librarywidget.model.Book
import com.example.librarywidget.model.initialSampleBooks
import com.example.librarywidget.navigation.BottomNavigation
import com.example.librarywidget.navigation.Destination
import com.example.librarywidget.ui.screens.GrowthScreen
import com.example.librarywidget.ui.screens.LibraryScreen
import com.example.librarywidget.ui.screens.StreakScreen
import com.example.librarywidget.ui.screens.TipsScreen
import com.example.librarywidget.ui.theme.LibraryWidgetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LibraryWidgetTheme {
                ShelfApp()
            }
        }
    }
}

@Composable
fun ShelfApp() {
    val navHostController = rememberNavController()
    val books = remember { mutableStateListOf<Book>().apply { addAll(initialSampleBooks) } }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigation(
                navHostController = navHostController
            )
        }
    ) { innerPadding ->

        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navHostController,
            startDestination = Destination.Library
        ) {
            composable< Destination.Library>{
                LibraryScreen(
                    books = books,
                    onAddBook = { newBook -> books.add(0, newBook) },
                    onUpdateBook = { updatedBook ->
                        val index = books.indexOfFirst { it.id == updatedBook.id }
                        if (index != -1) {
                            books[index] = updatedBook
                        }
                    },
                    onDeleteBook = { bookId ->
                        books.removeAll { it.id == bookId }
                    },
                    modifier = Modifier
                )
            }
            composable<Destination.Streak>{
                StreakScreen()
            }
            composable<Destination.Growth>{
                GrowthScreen()
            }
            composable<Destination.Tips>{
                TipsScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShelfAppPreview() {
    LibraryWidgetTheme {
        ShelfApp()
    }
}
