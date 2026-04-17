package com.example.lab4.adapters.place

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R

class PlaceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val ivIcon: ImageView = itemView.findViewById(R.id.ivPlaceIcon)
    val tvName: TextView = itemView.findViewById(R.id.tvPlaceName)
    val tvDesc: TextView = itemView.findViewById(R.id.tvPlaceDesc)
}