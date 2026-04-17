package com.example.lab4.adapters.category

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R

class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val ivIcon: ImageView = itemView.findViewById(R.id.categoryIcon)
    val tvName: TextView = itemView.findViewById(R.id.categoryName)
}