package com.example.educourse

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity // PERBAIKAN 1: Typo importx jadi androidx
import androidx.core.content.ContextCompat // PERBAIKAN 2: Tambah import ini
import com.example.educourse.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Ambil Data dari QuizActivity
        val correctCount = intent.getIntExtra("extra_correct", 0)
        val totalQuestions = intent.getIntExtra("extra_total", 5)

        // 2. Hitung Persentase
        val percentage = (correctCount.toDouble() / totalQuestions.toDouble() * 100).toInt()

        // 3. Tampilkan Data ke UI
        binding.tvScorePercentage.text = "$percentage%"
        binding.tvSummary.text = "You answered $correctCount out of $totalQuestions questions correctly."

        // Ubah ucapan & warna berdasarkan skor
        if (percentage >= 70) {
            binding.tvGreeting.text = "Great Job!"
            // PERBAIKAN 3: Ganti cara ambil warna biar support semua HP
            binding.tvGreeting.setTextColor(ContextCompat.getColor(this, R.color.primary_blue))
        } else {
            binding.tvGreeting.text = "Keep Practicing!"
            // PERBAIKAN 3: Ganti cara ambil warna
            binding.tvGreeting.setTextColor(ContextCompat.getColor(this, R.color.red_error))
        }

        // Tombol Balik ke Dashboard
        binding.btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}