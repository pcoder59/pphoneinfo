package com.example.pphoneinfo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val osInfoBtn: Button = findViewById(R.id.btnOsInfo)

        osInfoBtn.setOnClickListener {
            val intent = Intent(this, OsInfoActivity::class.java)
            startActivity(intent)
        }
    }
}