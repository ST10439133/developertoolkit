package com.camryn.developertoolkit.util

import android.content.Context
import android.content.Intent
import com.camryn.developertoolkit.model.Device

fun shareDevice(context: Context, device: Device) {
    val text = """
        Device: ${device.name}
        Brand: ${device.brand}
        Category: ${device.category}
        Price: R${"%.2f".format(device.price)}
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }

    context.startActivity(Intent.createChooser(intent, "Share device"))
}