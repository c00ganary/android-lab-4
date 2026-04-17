package com.example.lab4.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lab4.data.CityRepository

class MainViewModel : ViewModel() {

    val selectedCategoryId = MutableLiveData(1)
    val selectedPlaceId = MutableLiveData<Int?>(null)

    fun selectCategory(categoryId: Int) {
        selectedCategoryId.value = categoryId
    }

    fun selectPlace(placeId: Int) {
        selectedPlaceId.value = placeId
    }

    fun getPlacesForCategory(categoryId: Int) =
        CityRepository.getPlacesByCategory(categoryId)

    fun getSelectedPlace() =
        selectedPlaceId.value?.let { CityRepository.getPlaceById(it) }

    fun getCategories() = CityRepository.categories

    fun getSelectedCategory() =
        selectedCategoryId.value?.let { CityRepository.getCategoryById(it) }

    fun getPopularPlaces() = CityRepository.getPopularPlaces()
}
