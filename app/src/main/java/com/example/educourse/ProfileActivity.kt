package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.educourse.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Tombol My Courses -> Buka Halaman Kursus Saya
        binding.btnMyCourses.setOnClickListener {
            val intent = Intent(this, MyCoursesActivity::class.java)
            startActivity(intent)
        }

        // 2. Tombol Settings -> Buka Halaman Settings (Yang baru kita buat)
        binding.btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        // 3. Tombol Logout -> Keluar Aplikasi / Balik ke Login
        binding.btnLogout.setOnClickListener {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()

            // Logika Logout: Hapus semua activity dan balik ke Login (Jika ada LoginActivity)
            // Atau tutup aplikasi saja untuk sementara:
            finishAffinity()
        }
    }
}