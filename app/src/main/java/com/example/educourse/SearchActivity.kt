package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.educourse.databinding.ActivitySearchBinding
import java.util.Locale

class SearchActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchBinding
    private val allCourses = ArrayList<CourseModel>() // Data Asli
    private val displayList = ArrayList<CourseModel>() // Data yang Tampil (difilter)
    private lateinit var adapter: CourseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Siapkan Data (Sekarang pakai gambar asli!)
        allCourses.addAll(getListCourses())
        displayList.addAll(allCourses)

        // 2. Setup RecyclerView
        adapter = CourseAdapter(displayList)
        binding.rvSearch.layoutManager = LinearLayoutManager(this)
        binding.rvSearch.adapter = adapter

        // Update teks jumlah awal
        binding.tvResultCount.text = "(Showing ${displayList.size} courses)"

        // Logic Klik Item
        adapter.setOnItemClickCallback(object : CourseAdapter.OnItemClickCallback {
            override fun onItemClicked(data: CourseModel) {
                val intent = Intent(this@SearchActivity, DetailActivity::class.java)
                intent.putExtra("extra_course", data)
                startActivity(intent)
            }
        })

        // 3. Logic Pencarian (Real-time Filter)
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val keyword = s.toString().lowercase(Locale.getDefault())
                filterData(keyword)
            }
        })
    }

    private fun filterData(keyword: String) {
        displayList.clear()
        if (keyword.isEmpty()) {
            displayList.addAll(allCourses)
            binding.tvResultCount.text = "(Showing all courses)"
        } else {
            for (item in allCourses) {
                // Cek apakah Judul atau Kategori mengandung kata kunci
                if (item.title.lowercase(Locale.getDefault()).contains(keyword) ||
                    item.category.lowercase(Locale.getDefault()).contains(keyword)) {
                    displayList.add(item)
                }
            }
            // Update teks jumlah hasil
            binding.tvResultCount.text = "(Found ${displayList.size} results)"
        }
        adapter.notifyDataSetChanged() // Refresh list
    }

    // --- DATA DUMMY DENGAN GAMBAR ASLI ---
    // Pastikan kamu sudah punya gambar img_android, img_design, dll di folder drawable
    private fun getListCourses(): ArrayList<CourseModel> {
        val list = ArrayList<CourseModel>()

        list.add(CourseModel("Android Development Masterclass", "Coding", 4.9, "Belajar membuat aplikasi Android dari nol.",
            R.drawable.img_android)) // <-- Pakai gambar asli

        list.add(CourseModel("UI/UX Design Fundamentals", "Design", 4.8, "Dasar desain antarmuka pengguna.",
            R.drawable.img_design)) // <-- Pakai gambar asli

        list.add(CourseModel("Digital Marketing 101", "Business", 4.5, "Strategi pemasaran digital modern.",
            R.drawable.img_marketing)) // <-- Pakai gambar asli

        list.add(CourseModel("Python for Data Science", "Data", 4.7, "Analisis data dengan Python.",
            R.drawable.img_python)) // <-- Pakai gambar asli

        list.add(CourseModel("Photography Basics", "Art", 4.6, "Teknik dasar fotografi.",
            R.drawable.img_camera)) // <-- Pakai gambar asli

        return list
    }
}