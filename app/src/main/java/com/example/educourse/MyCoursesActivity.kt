package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.educourse.databinding.ActivityMyCoursesBinding

class MyCoursesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyCoursesBinding
    private val list = ArrayList<CourseModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyCoursesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. SETUP TOMBOL BACK
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish() // Kembali ke halaman sebelumnya
        }

        // 2. MASUKKAN DATA DENGAN GAMBAR ASLI
        // Pastikan nama file gambar (R.drawable.xxx) sesuai dengan yang kamu punya di folder drawable

        list.add(CourseModel(
            "Android Development Masterclass",
            "Coding",
            4.9,
            "Lanjutkan modul 5: RecyclerView & Adapter.",
            R.drawable.img_android  // <-- Pake Foto Android
        ))

        list.add(CourseModel(
            "UI/UX Design Fundamentals",
            "Design",
            4.8,
            "Progres: Membuat Wireframe aplikasi mobile.",
            R.drawable.img_design   // <-- Pake Foto Design
        ))

        list.add(CourseModel(
            "Digital Marketing 101",
            "Business",
            4.5,
            "Mempelajari Facebook Ads Manager.",
            R.drawable.img_marketing // <-- Pake Foto Marketing
        ))

        // 3. TAMPILKAN LIST
        binding.rvMyCourses.layoutManager = LinearLayoutManager(this)
        val adapter = CourseAdapter(list)
        binding.rvMyCourses.adapter = adapter

        // Klik pindah ke Detail
        adapter.setOnItemClickCallback(object : CourseAdapter.OnItemClickCallback {
            override fun onItemClicked(data: CourseModel) {
                val intent = Intent(this@MyCoursesActivity, DetailActivity::class.java)
                intent.putExtra("extra_course", data)
                startActivity(intent)
            }
        })
    }
}