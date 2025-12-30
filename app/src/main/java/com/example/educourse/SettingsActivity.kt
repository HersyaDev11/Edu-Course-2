package com.example.educourse

import android.os.Bundle
import android.widget.ImageView
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 1. Sambungkan ke Layout XML yang benar
        setContentView(R.layout.activity_settings)

        // 2. Kodingan Tombol Back
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish() // Kembali ke menu sebelumnya
        }

        // 3. Kodingan Switch Notifikasi (Contoh)
        val switchNotif = findViewById<Switch>(R.id.switchNotification)
        switchNotif.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Notifications ON", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Notifications OFF", Toast.LENGTH_SHORT).show()
            }
        }
    }
}