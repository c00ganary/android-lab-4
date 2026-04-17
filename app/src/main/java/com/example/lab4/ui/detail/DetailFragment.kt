package com.example.lab4.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.lab4.R
import com.example.lab4.ui.MainViewModel

class DetailFragment : Fragment() {

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val place = viewModel.getSelectedPlace() ?: return
        view.findViewById<ImageView>(R.id.ivDetailImage).setImageResource(place.imageRes)
        view.findViewById<TextView>(R.id.tvDetailName).text = getString(place.nameRes)
        view.findViewById<TextView>(R.id.tvDetailDesc).text = getString(place.fullDescRes)
    }
}
