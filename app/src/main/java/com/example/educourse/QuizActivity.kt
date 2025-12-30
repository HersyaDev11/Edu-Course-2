package com.example.educourse

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.educourse.databinding.ActivityQuizBinding

// Wadah data soal
data class QuestionModel(
    val question: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val correctAnswerIndex: Int // 0=A, 1=B, 2=C, 3=D
)

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private lateinit var questionsList: ArrayList<QuestionModel>
    private var currentPosition = 0

    // --- PERUBAHAN 1: Variabel untuk hitung jawaban benar ---
    private var correctAnswersCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Data Soal (Masih sama seperti sebelumnya)
        questionsList = ArrayList()
        questionsList.add(QuestionModel("Apa bahasa pemrograman resmi untuk Android Native?", "Python", "Kotlin", "PHP", "Swift", 1))
        questionsList.add(QuestionModel("File XML di Android Studio digunakan untuk mengatur...", "Logic Program", "Database", "Layout Interface", "Koneksi Internet", 2))
        questionsList.add(QuestionModel("Fungsi 'Intent' pada Android adalah untuk...", "Pindah Halaman", "Menghapus Data", "Membuat Loop", "Design Gambar", 0))
        questionsList.add(QuestionModel("Folder 'res/drawable' berfungsi untuk menyimpan...", "Kode Java", "Gambar/Aset", "Layout XML", "Konfigurasi App", 1))
        questionsList.add(QuestionModel("Manakah yang BUKAN Lifecycle Activity?", "onCreate", "onStop", "onDestroy", "onFly", 3))

        setQuestion()

        // Logic Tombol Next/Finish
        binding.btnSubmitQuiz.setOnClickListener {
            val selectedOptionId = binding.rgOptions.checkedRadioButtonId

            if (selectedOptionId != -1) {
                var answerIndex = -1
                when (selectedOptionId) {
                    binding.rbOption1.id -> answerIndex = 0
                    binding.rbOption2.id -> answerIndex = 1
                    binding.rbOption3.id -> answerIndex = 2
                    binding.rbOption4.id -> answerIndex = 3
                }

                // --- PERUBAHAN 2: Cek jawaban dan tambah counter ---
                if (answerIndex == questionsList[currentPosition].correctAnswerIndex) {
                    correctAnswersCount++ // Tambah 1 jika benar
                }

                currentPosition++

                if (currentPosition < questionsList.size) {
                    setQuestion()
                    binding.rgOptions.clearCheck()
                } else {
                    // --- PERUBAHAN 3: Kirim data jumlah benar & total soal ke Result ---
                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("extra_correct", correctAnswersCount)
                    intent.putExtra("extra_total", questionsList.size)
                    startActivity(intent)
                    finish()
                }
            } else {
                Toast.makeText(this, "Pilih jawaban dulu!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setQuestion() {
        val question = questionsList[currentPosition]
        binding.tvQuestionNumber.text = "Question ${currentPosition + 1}/${questionsList.size}"
        binding.tvQuestion.text = question.question
        binding.rbOption1.text = question.option1
        binding.rbOption2.text = question.option2
        binding.rbOption3.text = question.option3
        binding.rbOption4.text = question.option4

        if (currentPosition == questionsList.size - 1) {
            binding.btnSubmitQuiz.text = "Finish Quiz"
        } else {
            binding.btnSubmitQuiz.text = "Next Question"
        }
    }
}