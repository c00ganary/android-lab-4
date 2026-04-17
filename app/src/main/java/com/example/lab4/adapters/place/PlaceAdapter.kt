package com.example.lab4.adapters.place

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R
import com.example.lab4.data.Place

class PlaceAdapter(
    private val places: List<Place>,
    private val onClick: (Place) -> Unit
) : RecyclerView.Adapter<PlaceViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_place, parent, false)
        return PlaceViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {
        val place = places[position]
        val context = holder.itemView.context
        holder.ivIcon.setImageResource(place.imageRes)
        holder.tvName.text = context.getString(place.nameRes)
        holder.tvDesc.text = context.getString(place.descriptionRes)
        holder.itemView.setOnClickListener { onClick(place) }
    }

    override fun getItemCount() = places.size
}