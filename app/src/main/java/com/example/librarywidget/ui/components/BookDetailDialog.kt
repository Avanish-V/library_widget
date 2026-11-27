package com.example.librarywidget.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.librarywidget.model.Book
import com.example.librarywidget.model.StorageType
import com.example.librarywidget.ui.theme.textMuted

@Composable
fun BookDetailDialog(
    book: Book,
    onDismiss: () -> Unit,
    onUpdateBook: (Book) -> Unit,
    onDeleteBook: (String) -> Unit
) {
    var readPagesText by remember { mutableStateOf(book.readPages.toString()) }
    var isOnWidget by remember { mutableStateOf(book.isOnWidget) }
    var storageType by remember { mutableStateOf(book.storageType) }

    val colorScheme = MaterialTheme.colorScheme

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = colorScheme.surfaceContainerLow,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp, 36.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(book.coverColor)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = book.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onSurface
                        )
                        Text(
                            text = "${book.type} · Total ${book.totalPages} pages",
                            fontSize = 13.sp,
                            color = colorScheme.textMuted
                        )
                    }
                }

                Surface(
                    color = if (storageType == StorageType.CLOUD) colorScheme.secondaryContainer else colorScheme.surfaceContainer,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, if (storageType == StorageType.CLOUD) colorScheme.secondary else colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (storageType == StorageType.CLOUD) Icons.Outlined.CloudDone else Icons.Outlined.CloudUpload,
                                contentDescription = null,
                                tint = if (storageType == StorageType.CLOUD) colorScheme.secondary else colorScheme.textMuted,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (storageType == StorageType.CLOUD) "Cloud Storage" else "Local Storage",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (storageType == StorageType.CLOUD) colorScheme.onSecondaryContainer else colorScheme.onSurface
                                )
                                Text(
                                    text = if (storageType == StorageType.CLOUD) "Backed up in cloud forever" else "Saved on this device",
                                    fontSize = 12.sp,
                                    color = colorScheme.textMuted
                                )
                            }
                        }

                        if (storageType == StorageType.LOCAL) {
                            OutlinedButton(
                                onClick = { storageType = StorageType.CLOUD },
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, colorScheme.secondary),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Text("Backup", color = colorScheme.secondary, fontSize = 12.sp)
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = readPagesText,
                    onValueChange = { readPagesText = it.filter { char -> char.isDigit() } },
                    label = { Text("Pages Read", color = colorScheme.textMuted) },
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

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Show on Widget",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colorScheme.onSurface
                        )
                        Text(
                            text = "Pins book cover to your home screen widget",
                            fontSize = 12.sp,
                            color = colorScheme.textMuted
                        )
                    }

                    Switch(
                        checked = isOnWidget,
                        onCheckedChange = { isOnWidget = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = colorScheme.onPrimary,
                            checkedTrackColor = colorScheme.primary,
                            uncheckedThumbColor = colorScheme.onSurface,
                            uncheckedTrackColor = colorScheme.outlineVariant
                        )
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = { onDeleteBook(book.id) },
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colorScheme.error),
                        modifier = Modifier.height(44.dp)
                    ) {
                        Text("Delete", color = colorScheme.error)
                    }

                    Row {
                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, colorScheme.outline),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Text("Cancel", color = colorScheme.onSurface)
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                val newReadPages = (readPagesText.toIntOrNull() ?: book.readPages)
                                    .coerceIn(0, book.totalPages)
                                onUpdateBook(
                                    book.copy(
                                        readPages = newReadPages,
                                        isOnWidget = isOnWidget,
                                        storageType = storageType
                                    )
                                )
                            },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorScheme.primary,
                                contentColor = colorScheme.onPrimary
                            ),
                            modifier = Modifier.height(44.dp)
                        ) {
                            Text("Save", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
