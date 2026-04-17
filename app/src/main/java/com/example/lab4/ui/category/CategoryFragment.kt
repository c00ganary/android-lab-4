package com.example.lab4.ui.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.R
import com.example.lab4.adapters.place.PlaceAdapter
import com.example.lab4.ui.MainViewModel

class CategoryFragment : Fragment() {

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_category, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.selectedCategoryId.observe(viewLifecycleOwner) { categoryId ->
            val places = viewModel.getPlacesForCategory(categoryId)
            recyclerView.adapter = PlaceAdapter(places) { place ->
                viewModel.selectPlace(place.id)
                findNavController().navigate(R.id.action_category_to_detail)
            }
        }
    }
}