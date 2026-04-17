package com.example.lab4.data

import com.example.lab4.R
import kotlin.random.Random

object CityRepository {

    val categories = listOf(
        Category(1, R.string.category_restaurants, R.drawable.ic_restaurant),
        Category(2, R.string.category_parks,       R.drawable.ic_park),
        Category(3, R.string.category_hotels,      R.drawable.ic_hotel),
        Category(4, R.string.category_museums,     R.drawable.ic_museum),
        Category(5, R.string.category_entertainment, R.drawable.ic_entertainment)
    )

    val places = listOf(
        Place(1, R.string.place_r1_name, R.string.place_r1_desc, R.string.place_r1_full, 1, R.drawable.place_r1),
        Place(2, R.string.place_r2_name, R.string.place_r2_desc, R.string.place_r2_full, 1, R.drawable.place_r2),
        Place(3, R.string.place_r3_name, R.string.place_r3_desc, R.string.place_r3_full, 1, R.drawable.place_r3),
        Place(4, R.string.place_r4_name, R.string.place_r4_desc, R.string.place_r4_full, 1, R.drawable.place_r4),
        Place(5, R.string.place_r5_name, R.string.place_r5_desc, R.string.place_r5_full, 1, R.drawable.place_r5),

        Place(6,  R.string.place_p1_name, R.string.place_p1_desc, R.string.place_p1_full, 2, R.drawable.place_p1),
        Place(7,  R.string.place_p2_name, R.string.place_p2_desc, R.string.place_p2_full, 2, R.drawable.place_p2),
        Place(8,  R.string.place_p3_name, R.string.place_p3_desc, R.string.place_p3_full, 2, R.drawable.place_p3),
        Place(9,  R.string.place_p4_name, R.string.place_p4_desc, R.string.place_p4_full, 2, R.drawable.place_p4),
        Place(10, R.string.place_p5_name, R.string.place_p5_desc, R.string.place_p5_full, 2, R.drawable.place_p5),

        Place(11, R.string.place_h1_name, R.string.place_h1_desc, R.string.place_h1_full, 3, R.drawable.place_h1),
        Place(12, R.string.place_h2_name, R.string.place_h2_desc, R.string.place_h2_full, 3, R.drawable.place_h2),
        Place(13, R.string.place_h3_name, R.string.place_h3_desc, R.string.place_h3_full, 3, R.drawable.place_h3),
        Place(14, R.string.place_h4_name, R.string.place_h4_desc, R.string.place_h4_full, 3, R.drawable.place_h4),
        Place(15, R.string.place_h5_name, R.string.place_h5_desc, R.string.place_h5_full, 3, R.drawable.place_h5),

        Place(16, R.string.place_m1_name, R.string.place_m1_desc, R.string.place_m1_full, 4, R.drawable.place_m1),
        Place(17, R.string.place_m2_name, R.string.place_m2_desc, R.string.place_m2_full, 4, R.drawable.place_m2),
        Place(18, R.string.place_m3_name, R.string.place_m3_desc, R.string.place_m3_full, 4, R.drawable.place_m3),
        Place(19, R.string.place_m4_name, R.string.place_m4_desc, R.string.place_m4_full, 4, R.drawable.place_m4),
        Place(20, R.string.place_m5_name, R.string.place_m5_desc, R.string.place_m5_full, 4, R.drawable.place_m5),

        Place(21, R.string.place_e1_name, R.string.place_e1_desc, R.string.place_e1_full, 5, R.drawable.place_e1),
        Place(22, R.string.place_e2_name, R.string.place_e2_desc, R.string.place_e2_full, 5, R.drawable.place_e2),
        Place(23, R.string.place_e3_name, R.string.place_e3_desc, R.string.place_e3_full, 5, R.drawable.place_e3),
        Place(24, R.string.place_e4_name, R.string.place_e4_desc, R.string.place_e4_full, 5, R.drawable.place_e4),
        Place(25, R.string.place_e5_name, R.string.place_e5_desc, R.string.place_e5_full, 5, R.drawable.place_e5)
    )
    fun getPopularPlaces(): List<Place> {
        return places.shuffled(Random(9009)).take(5)
    }
    fun getPlacesByCategory(categoryId: Int) = places.filter { it.categoryId == categoryId }
    fun getPlaceById(id: Int) = places.first { it.id == id }

    fun getCategoryById(id: Int) = categories.first { it.id == id }
}
