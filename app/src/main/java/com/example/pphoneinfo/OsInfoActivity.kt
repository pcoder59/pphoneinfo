package com.example.pphoneinfo

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class OsInfoActivity : AppCompatActivity() {
    fun getSkinName(): String {
        val manufacturer = Build.MANUFACTURER.lowercase(Locale.getDefault())

        if (manufacturer == "xiaomi" || manufacturer == "redmi" || manufacturer == "poco") {
            // Distinguishing MIUI vs HyperOS strictly requires SystemProperties
            // Fallback assumption for newer devices (2024+):
            if (Build.VERSION.SDK_INT >= 34) return "HyperOS"
            return "MIUI"
        }
        if (manufacturer == "samsung") return "One UI"
        if (manufacturer == "oppo" || manufacturer == "realme") return "ColorOS" // Realme UI is based on ColorOS

        if (manufacturer == "vivo") return "Funtouch OS" // Or OriginOS in China

        if (manufacturer == "oneplus") return "OxygenOS" // Or ColorOS on newer models

        if (manufacturer == "nothing") return "Nothing OS"
        if (manufacturer == "motorola") return "My UX"

        return "Stock Android"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.osinfoactivity)

        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Phone Info"

        val osInfoText: TextView = findViewById(R.id.osInfoText)
        val btnShare: Button = findViewById(R.id.btnShare)

        val osInfo = """
                Device Manufacturer: ${Build.MANUFACTURER}
                Device Model: ${Build.MODEL}
                Android Version: ${Build.VERSION.RELEASE}
                SDK Version: ${Build.VERSION.SDK_INT}
                Manufacturer OS: ${getSkinName()}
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

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}