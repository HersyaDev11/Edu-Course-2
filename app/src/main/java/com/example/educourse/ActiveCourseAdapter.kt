package com.example.educourse

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Model Data Sederhana
data class ActiveModel(
    val title: String,
    val category: String,
    val progress: Int,
    val image: Int
)

class ActiveCourseAdapter(private val list: ArrayList<ActiveModel>) : RecyclerView.Adapter<ActiveCourseAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgBanner: ImageView = view.findViewById(R.id.imgActiveBanner)
        val tvCategory: TextView = view.findViewById(R.id.tvActiveCategory)
        val tvTitle: TextView = view.findViewById(R.id.tvActiveTitle)
        val pbCourse: ProgressBar = view.findViewById(R.id.pbCourse)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_active_course, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.tvTitle.text = item.title
        holder.tvCategory.text = item.category
        holder.pbCourse.progress = item.progress
        holder.imgBanner.setImageResource(item.image)
    }

    override fun getItemCount(): Int = list.size
}