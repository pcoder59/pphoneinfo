package com.example.pphoneinfo

import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val osInfoText: TextView = findViewById(R.id.osInfoText)
        val btnShare: Button = findViewById(R.id.btnShare)

        val osInfo = """
            Device Manufacturer: ${Build.MANUFACTURER}
            Device Model: ${Build.MODEL}
            Android Version: ${Build.VERSION.RELEASE}
            SDK Version: ${Build.VERSION.SDK_INT}
            Brand: ${Build.BRAND}
            Product: ${Build.PRODUCT}
            Hardware: ${Build.HARDWARE}
            Board: ${Build.BOARD}
            Bootloader: ${Build.BOOTLOADER}
            Display: ${Build.DISPLAY}
        """.trimIndent()

        osInfoText.text = osInfo

        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Device OS Information")
                putExtra(Intent.EXTRA_TEXT, osInfo)
            }
            startActivity(Intent.createChooser(shareIntent, "Share OS Info via"))
        }
    }
}