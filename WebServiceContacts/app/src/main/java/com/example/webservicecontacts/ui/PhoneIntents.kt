package com.example.webservicecontacts.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

fun dialPhoneNumber(context: Context, phoneNumber: String) {
    // Convert JSONPlaceholder's " x123" extension to a dialer pause.
    val dialable = phoneNumber.replace(Regex("\\s+x", RegexOption.IGNORE_CASE), ",")
    val intent = Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", dialable, null))
    if (intent.resolveActivity(context.packageManager) == null) {
        Toast.makeText(context, "No phone application is available.", Toast.LENGTH_SHORT).show()
        return
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No phone application is available.", Toast.LENGTH_SHORT).show()
    }
}
