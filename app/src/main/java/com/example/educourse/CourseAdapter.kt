package com.example.educourse

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.educourse.databinding.ItemCourseBinding

class CourseAdapter(private val listCourse: ArrayList<CourseModel>) :
    RecyclerView.Adapter<CourseAdapter.ListViewHolder>() {

    // Variable untuk menampung fungsi klik (biar bisa diklik nanti)
    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    // Kelas ViewHolder (Mengikat ID View)
    class ListViewHolder(var binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (title, category, rating, description, imageRes) = listCourse[position]

        holder.binding.apply {
            tvTitle.text = title
            tvCategory.text = category.uppercase()
            tvRating.text = rating.toString()
            imgCourse.setImageResource(imageRes)

            // Aksi saat item diklik
            root.setOnClickListener {
                onItemClickCallback?.onItemClicked(listCourse[holder.adapterPosition])
            }
        }
    }

    override fun getItemCount(): Int = listCourse.size

    // Interface untuk klik
    interface OnItemClickCallback {
        fun onItemClicked(data: CourseModel)
    }
}