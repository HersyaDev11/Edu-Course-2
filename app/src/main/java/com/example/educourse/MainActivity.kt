package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSnapHelper // Biar gesernya enak
import com.example.educourse.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // 1. Siapkan DUA list (Satu untuk atas, satu untuk bawah)
    private val activeList = ArrayList<ActiveModel>()
    private val recommendedList = ArrayList<CourseModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- SETUP NAVIGATION ---
        setupNavigation()

        // --- SETUP LIST ATAS (HORIZONTAL) ---
        // Masukkan data dummy
        activeList.add(ActiveModel("UI/UX Design Fundamentals", "Design", 75, R.drawable.img_design))
        activeList.add(ActiveModel("Android Expert", "Coding", 30, R.drawable.img_android))
        activeList.add(ActiveModel("Business Strategy", "Business", 50, R.drawable.img_marketing))

        // Tampilkan
        binding.rvActiveCourses.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        val activeAdapter = ActiveCourseAdapter(activeList)
        binding.rvActiveCourses.adapter = activeAdapter

        // Biar gesernya cekat-cekit pas di tengah (Snap)
        val snapHelper = LinearSnapHelper()
        snapHelper.attachToRecyclerView(binding.rvActiveCourses)


        // --- SETUP LIST BAWAH (VERTICAL) ---
        binding.rvCourses.setHasFixedSize(true)
        binding.rvCourses.isNestedScrollingEnabled = false

        recommendedList.addAll(getListCourses()) // Ambil data bawah

        binding.rvCourses.layoutManager = LinearLayoutManager(this)
        val recommendedAdapter = CourseAdapter(recommendedList)
        binding.rvCourses.adapter = recommendedAdapter

        // Klik item bawah -> Pindah ke Detail
        recommendedAdapter.setOnItemClickCallback(object : CourseAdapter.OnItemClickCallback {
            override fun onItemClicked(data: CourseModel) {
                val intent = Intent(this@MainActivity, DetailActivity::class.java)
                intent.putExtra("extra_course", data)
                startActivity(intent)
            }
        })
    }

    // Fungsi Data Bawah
    private fun getListCourses(): ArrayList<CourseModel> {
        val list = ArrayList<CourseModel>()
        list.add(CourseModel("Android Development Masterclass", "Coding", 4.9, "Deskripsi...", R.drawable.img_android))
        list.add(CourseModel("Python for Data Science", "Data", 4.7, "Deskripsi...", R.drawable.img_python))
        list.add(CourseModel("Digital Marketing 101", "Business", 4.5, "Deskripsi...", R.drawable.img_marketing))
        list.add(CourseModel("Photography Basics", "Art", 4.6, "Deskripsi...", R.drawable.img_camera))
        return list
    }

    private fun setupNavigation() {
        binding.navHome.setOnClickListener { Toast.makeText(this, "Sudah di Home", Toast.LENGTH_SHORT).show() }
        binding.navSearch.setOnClickListener { startActivity(Intent(this, SearchActivity::class.java)) }
        binding.navCourses.setOnClickListener { startActivity(Intent(this, MyCoursesActivity::class.java)) }
        binding.navProfile.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        binding.btnProfileImage.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
    }
}