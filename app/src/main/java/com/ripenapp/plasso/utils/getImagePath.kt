package com.ripenapp.plasso.utils

import android.app.Activity
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.provider.DocumentsContract
import android.provider.MediaStore
import java.util.regex.Pattern

fun getVideoPathFromUri(context: Context, videoUri: Uri): String? {
    var path: String? = null

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT && DocumentsContract.isDocumentUri(
            context,
            videoUri
        )
    ) {
        // Document URI (e.g., content://com.android.providers.media.documents/document/video:12345)
        val documentId = DocumentsContract.getDocumentId(videoUri)
        val id = documentId.split(":")[1]

        val selection = MediaStore.Video.Media._ID + "=?"
        val selectionArgs = arrayOf(id)

        val column = "_data"
        val projection = arrayOf(column)

        val contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI
        val cursor: Cursor? =
            context.contentResolver.query(contentUri, projection, selection, selectionArgs, null)

        cursor?.use {
            if (it.moveToFirst()) {
                val columnIndex = it.getColumnIndexOrThrow(column)
                path = it.getString(columnIndex)
            }
        }
    } else {
        // MediaStore URI
        val projection = arrayOf(MediaStore.Video.Media.DATA)
        val cursor: Cursor? = context.contentResolver.query(videoUri, projection, null, null, null)

        cursor?.use {
            if (it.moveToFirst()) {
                val columnIndex = it.getColumnIndexOrThrow(MediaStore.Video.Media.DATA)
                path = it.getString(columnIndex)
            }
        }
    }

    return path
}
fun getRealPathFromURI11(activity: Activity, uri: Uri?): String? {
    var filePath = ""

    val p = Pattern.compile("(\\d+)$")
    val m = p.matcher(uri.toString())
    if (!m.find()) {
        return filePath
    }
    val imgId = m.group()

    val column = arrayOf(MediaStore.Images.Media.DATA)
    val sel = MediaStore.Images.Media._ID + "=?"

    val cursor: Cursor = activity.getContentResolver().query(
        MediaStore.Images.Media.EXTERNAL_CONTENT_URI, column, sel, arrayOf<String>(imgId), null
    )!!

    val columnIndex = cursor.getColumnIndex(column[0])

    if (cursor.moveToFirst()) {
        filePath = cursor.getString(columnIndex)
    }
    cursor.close()

    return filePath
}