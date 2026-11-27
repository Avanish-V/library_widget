package com.example.librarywidget.util

import android.content.Context
import android.content.Intent
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns

object PdfUtils {
    fun calculatePageCount(context: Context, uri: Uri): Int? {
        return try {
            val pfd: ParcelFileDescriptor? = context.contentResolver.openFileDescriptor(uri, "r")
            pfd?.use { descriptor ->
                val renderer = PdfRenderer(descriptor)
                val count = renderer.pageCount
                renderer.close()
                count
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun extractFileName(context: Context, uri: Uri): String? {
        return try {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use {
                if (it.moveToFirst()) {
                    val nameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (nameIndex != -1) {
                        val name = it.getString(nameIndex)
                        if (!name.isNullOrBlank()) {
                            return name.removeSuffix(".pdf").removeSuffix(".PDF")
                        }
                    }
                }
            }
            uri.lastPathSegment?.substringAfterLast('/')?.removeSuffix(".pdf")?.removeSuffix(".PDF")
        } catch (e: Exception) {
            uri.lastPathSegment?.substringAfterLast('/')?.removeSuffix(".pdf")?.removeSuffix(".PDF")
        }
    }

    fun openPdfInExternalApp(context: Context, fileUriString: String): Boolean {
        return try {
            val uri = Uri.parse(fileUriString)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
