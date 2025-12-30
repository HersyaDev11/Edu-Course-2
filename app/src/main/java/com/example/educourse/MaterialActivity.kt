package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.example.educourse.databinding.ActivityMaterialBinding

class MaterialActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMaterialBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMaterialBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. SETUP VIDEO YOUTUBE AGAR AUTOPLAY
        val webView = binding.webViewVideo

        // Setting wajib untuk YouTube
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        // --- KUNCI AUTOPLAY ADA DI SINI ---
        // Matikan syarat "harus ada sentuhan jari" agar video bisa jalan sendiri
        webView.settings.mediaPlaybackRequiresUserGesture = false
        // ----------------------------------

        webView.settings.loadWithOverviewMode = true
        webView.settings.useWideViewPort = true
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()

        // 2. MASUKKAN URL DENGAN PARAMETER AUTOPLAY
        val videoId = "WvhQhj4n6b8"
        // Tambahkan "?autoplay=1" di belakang link agar YouTube tahu harus langsung play
        val videoUrl = "https://www.youtube.com/embed/$videoId?autoplay=1"

        webView.loadUrl(videoUrl)


        // 3. SETUP DATA TEXT (Judul Materi)
        val courseTitle = intent.getStringExtra("extra_title")
        if (courseTitle != null) {
            binding.tvMaterialTitle.text = courseTitle
        }

        // 4. TOMBOL QUIZ
        binding.btnStartQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
        }
    }
}