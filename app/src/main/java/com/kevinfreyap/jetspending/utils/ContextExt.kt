package com.kevinfreyap.jetspending.utils

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.widget.Toast
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.net.toUri
import com.kevinfreyap.jetspending.R

// Utility extension to find Activity from Compose Context
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

fun Context.openUrl(
    url: String,
    toolbarColor: Int? = null
) {
    val uri = url.toUri()

    try {
        val builder = CustomTabsIntent.Builder()
        if (toolbarColor != null) {
            val params = CustomTabColorSchemeParams.Builder()
                .setToolbarColor(toolbarColor)
                .build()
            builder.setDefaultColorSchemeParams(params)
        }
        builder.build().launchUrl(this, uri)
    } catch (_: Exception) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.error_no_browser_to_open_link, Toast.LENGTH_SHORT).show()
        }
    }
}