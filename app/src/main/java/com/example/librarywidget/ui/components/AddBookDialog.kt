package com.example.librarywidget.ui.components

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.librarywidget.model.Book
import com.example.librarywidget.model.StorageType
import com.example.librarywidget.ui.theme.BookAmber
import com.example.librarywidget.ui.theme.BookBlue
import com.example.librarywidget.ui.theme.BookCoral
import com.example.librarywidget.ui.theme.BookLilac
import com.example.librarywidget.ui.theme.BookMint
import com.example.librarywidget.ui.theme.BookOlive
import com.example.librarywidget.ui.theme.BookPink
import com.example.librarywidget.ui.theme.BookRose
import com.example.librarywidget.ui.theme.BookSand
import com.example.librarywidget.ui.theme.BookSeafoam
import com.example.librarywidget.ui.theme.BookSky
import com.example.librarywidget.ui.theme.BookTeal
import com.example.librarywidget.ui.theme.textMuted
import com.example.librarywidget.util.PdfUtils
import java.util.UUID

private val paletteColors = listOf(
    BookCoral, BookBlue, BookMint, BookLilac, BookAmber, BookTeal,
    BookPink, BookOlive, BookSand, BookSky, BookRose, BookSeafoam
)

@Composable
fun AddBookDialog(
    onDismiss: () -> Unit,
    onAddBook: (Book) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var totalPagesText by remember { mutableStateOf("300") }
    var selectedColor by remember { mutableStateOf(paletteColors.first()) }
    var storageType by remember { mutableStateOf(StorageType.LOCAL) }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var selectedFileName by remember { mutableStateOf<String?>(null) }
    var autoDetectedPagesCount by remember { mutableStateOf<Int?>(null) }

    val colorScheme = MaterialTheme.colorScheme
    val context = LocalContext.current

    val pdfPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION
                context.contentResolver.takePersistableUriPermission(uri, takeFlags)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            selectedUri = uri
            val extractedName = PdfUtils.extractFileName(context, uri)
            val detectedPages = PdfUtils.calculatePageCount(context, uri)

            if (!extractedName.isNullOrBlank()) {
                selectedFileName = extractedName
                if (title.isBlank()) {
                    title = extractedName
                }
            }

            if (detectedPages != null && detectedPages > 0) {
                totalPagesText = detectedPages.toString()
                autoDetectedPagesCount = detectedPages
            }
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = colorScheme.surfaceContainerLow,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Add PDF",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onSurface
                )

                Text(
                    text = "Storage Location",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val isLocal = storageType == StorageType.LOCAL
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isLocal) colorScheme.primaryContainer else colorScheme.surfaceContainer
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isLocal) colorScheme.primary else colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { storageType = StorageType.LOCAL }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Smartphone,
                                contentDescription = "Local",
                                tint = if (isLocal) colorScheme.primary else colorScheme.textMuted,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Local PDF",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isLocal) colorScheme.onPrimaryContainer else colorScheme.onSurface
                            )
                            Text(
                                text = "On this device",
                                fontSize = 11.sp,
                                color = colorScheme.textMuted
                            )
                        }
                    }

                    val isCloud = storageType == StorageType.CLOUD
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCloud) colorScheme.secondaryContainer else colorScheme.surfaceContainer
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isCloud) colorScheme.secondary else colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .clickable { storageType = StorageType.CLOUD }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CloudUpload,
                                contentDescription = "Cloud Forever",
                                tint = if (isCloud) colorScheme.secondary else colorScheme.textMuted,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Cloud Forever",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCloud) colorScheme.onSecondaryContainer else colorScheme.onSurface
                            )
                            Text(
                                text = "Backed up forever",
                                fontSize = 11.sp,
                                color = colorScheme.textMuted
                            )
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(
                        onClick = { pdfPickerLauncher.launch(arrayOf("application/pdf")) },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = "Browse PDF",
                                tint = colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = selectedFileName ?: "Select PDF File from device",
                                color = colorScheme.onSurface,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    if (autoDetectedPagesCount != null) {
                        Surface(
                            color = colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Success",
                                    tint = colorScheme.onTertiaryContainer,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "PDF processed automatically: $autoDetectedPagesCount pages calculated",
                                    color = colorScheme.onTertiaryContainer,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Book Title", color = colorScheme.textMuted) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colorScheme.onSurface,
                        unfocusedTextColor = colorScheme.onSurface,
                        focusedBorderColor = colorScheme.primary,
                        unfocusedBorderColor = colorScheme.outline
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = totalPagesText,
                    onValueChange = { totalPagesText = it.filter { char -> char.isDigit() } },
                    label = {
                        Text(
                            text = if (autoDetectedPagesCount != null) "Total Pages (Auto-Calculated)" else "Total Pages",
                            color = if (autoDetectedPagesCount != null) colorScheme.tertiary else colorScheme.textMuted
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = colorScheme.onSurface,
                        unfocusedTextColor = colorScheme.onSurface,
                        focusedBorderColor = colorScheme.primary,
                        unfocusedBorderColor = colorScheme.outline
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Select Cover Color",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(6),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.height(90.dp)
                ) {
                    items(paletteColors) { color ->
                        val isSelected = color == selectedColor
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(color)
                                .clickable { selectedColor = color }
                                .then(
                                    if (isSelected) Modifier.border(2.dp, colorScheme.onSurface, CircleShape) else Modifier
                                )
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colorScheme.outline),
                        modifier = Modifier.height(44.dp)
                    ) {
                        Text("Cancel", color = colorScheme.onSurface)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Button(
                        onClick = {
                            if (title.isNotBlank()) {
                                val totalPages = totalPagesText.toIntOrNull() ?: 300
                                onAddBook(
                                    Book(
                                        id = UUID.randomUUID().toString(),
                                        title = title.trim(),
                                        type = "PDF",
                                        coverColor = selectedColor,
                                        readPages = 0,
                                        totalPages = totalPages,
                                        isOnWidget = false,
                                        storageType = storageType,
                                        fileUri = selectedUri?.toString()
                                    )
                                )
                            }
                        },
                        enabled = title.isNotBlank(),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (storageType == StorageType.CLOUD) colorScheme.secondary else colorScheme.primary,
                            contentColor = if (storageType == StorageType.CLOUD) colorScheme.onSecondary else colorScheme.onPrimary
                        ),
                        modifier = Modifier.height(44.dp)
                    ) {
                        Text(
                            text = if (storageType == StorageType.CLOUD) "Upload & Add" else "Add PDF",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
