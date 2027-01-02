package com.rain.browser.feature.browser.engine

import android.content.Context
import android.net.Uri
import java.io.FileNotFoundException
import java.io.IOException

object BrowserSafUriAccess {
    fun validateReadAccess(context: Context, uri: Uri): Uri? {
        if (uri.scheme != "content") return null
        return try {
            val descriptor = context.contentResolver.openFileDescriptor(uri, "r")
                ?: return null
            descriptor.use { }
            uri
        } catch (_: SecurityException) {
            null
        } catch (_: FileNotFoundException) {
            null
        } catch (_: IllegalArgumentException) {
            null
        } catch (_: IOException) {
            null
        }
    }
}
