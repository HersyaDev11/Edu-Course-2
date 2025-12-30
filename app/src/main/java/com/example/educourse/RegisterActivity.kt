package com.example.educourse

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.educourse.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Register
        binding.btnRegister.setOnClickListener {
            // Disini nanti logika simpan ke database/API
            // Untuk sekarang dummy saja
            Toast.makeText(this, "Account Created Successfully!", Toast.LENGTH_SHORT).show()
            finish() // Kembali ke halaman login
        }

        // Tombol Login (Pindah balik)
        binding.tvGoToLogin.setOnClickListener {
            finish()
        }
    }
}