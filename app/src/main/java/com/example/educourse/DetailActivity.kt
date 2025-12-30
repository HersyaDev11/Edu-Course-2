package com.example.educourse

import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.educourse.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Tangkap Data dari Intent
        // (Cara ini aman untuk semua versi Android)
        val dataCourse = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("extra_course", CourseModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("extra_course")
        }

        // 2. Tampilkan Data ke Layar
        if (dataCourse != null) {
            binding.apply {
                tvDetailTitle.text = dataCourse.title
                tvDetailCategory.text = dataCourse.category
                tvDetailRating.text = "⭐ ${dataCourse.rating}"
                tvDetailDesc.text = dataCourse.description
                imgDetail.setImageResource(dataCourse.imageRes)

                btnStartLearning.setOnClickListener {
                    // Pindah ke MaterialActivity
                    val intent = android.content.Intent(this@DetailActivity, MaterialActivity::class.java)
                    intent.putExtra("extra_title", dataCourse.title)
                    startActivity(intent)
                }
            }
        }
    }
}