package com.example.librarywidget.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librarywidget.model.Book
import com.example.librarywidget.model.BookFilter
import com.example.librarywidget.ui.components.AddBookDialog
import com.example.librarywidget.ui.components.BookCard
import com.example.librarywidget.ui.components.BookDetailDialog
import com.example.librarywidget.ui.components.FilterChipRow
import com.example.librarywidget.ui.components.PdfReaderDialog
import com.example.librarywidget.ui.components.ShelfSearchBar
import com.example.librarywidget.ui.theme.textMuted

@Composable
fun LibraryScreen(
    books: List<Book>,
    onAddBook: (Book) -> Unit,
    onUpdateBook: (Book) -> Unit,
    onDeleteBook: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(BookFilter.ALL) }
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedBookForDetail by remember { mutableStateOf<Book?>(null) }
    var selectedBookForReader by remember { mutableStateOf<Book?>(null) }
    val colorScheme = MaterialTheme.colorScheme

    val filteredBooks by remember(books, searchQuery, selectedFilter) {
        derivedStateOf {
            books.filter { book ->
                val matchesQuery = book.title.contains(searchQuery, ignoreCase = true)
                val matchesFilter = when (selectedFilter) {
                    BookFilter.ALL -> true
                    BookFilter.IN_PROGRESS -> book.isInProgress
                    BookFilter.NOT_STARTED -> book.isNotStarted
                    BookFilter.FINISHED -> book.isFinished
                }
                matchesQuery && matchesFilter
            }
        }
    }

    val inProgressCount = remember(books) {
        books.count { it.isInProgress }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Library",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${books.size} books · $inProgressCount in progress",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = colorScheme.textMuted
                    )
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(44.dp)
                        .background(colorScheme.surfaceContainer, CircleShape)
                        .border(1.dp, colorScheme.outlineVariant, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Tune,
                        contentDescription = "Filter settings",
                        tint = colorScheme.onBackground,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ShelfSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                placeholderText = "Search ${books.size} books"
            )

            Spacer(modifier = Modifier.height(14.dp))

            FilterChipRow(
                selectedFilter = selectedFilter,
                onFilterSelected = { selectedFilter = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (filteredBooks.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No books found",
                        color = colorScheme.textMuted,
                        fontSize = 15.sp
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 88.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(
                        items = filteredBooks,
                        key = { it.id }
                    ) { book ->
                        BookCard(
                            book = book,
                            onClick = { selectedBookForReader = book },
                            onLongClick = { selectedBookForDetail = book }
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            shape = RoundedCornerShape(50),
            containerColor = colorScheme.primary,
            contentColor = colorScheme.onPrimary,
            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 16.dp)
                .height(56.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Add PDF",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    if (showAddDialog) {
        AddBookDialog(
            onDismiss = { showAddDialog = false },
            onAddBook = { newBook ->
                onAddBook(newBook)
                showAddDialog = false
            }
        )
    }

    selectedBookForReader?.let { book ->
        PdfReaderDialog(
            book = book,
            onDismiss = { selectedBookForReader = null },
            onUpdateProgress = { newPage ->
                onUpdateBook(book.copy(readPages = newPage))
                selectedBookForReader = null
            }
        )
    }

    selectedBookForDetail?.let { book ->
        BookDetailDialog(
            book = book,
            onDismiss = { selectedBookForDetail = null },
            onUpdateBook = { updatedBook ->
                onUpdateBook(updatedBook)
                selectedBookForDetail = null
            },
            onDeleteBook = { bookId ->
                onDeleteBook(bookId)
                selectedBookForDetail = null
            }
        )
    }
}
