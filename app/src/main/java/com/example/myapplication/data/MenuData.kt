package com.example.myapplication.data

import com.example.myapplication.R

object MenuData {
    val menuList = listOf(
        MenuItem(
            "1",
            "Tonkotsu Ramen",
            85000,
            "Ramen dengan kuah kaldu tulang babi yang kental dan gurih, disajikan dengan chashu, telur ramen, dan nori.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "2",
            "Shoyu Ramen",
            75000,
            "Ramen klasik dengan kuah kaldu ayam yang bening dibumbui kecap asin Jepang premium.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "3",
            "Miso Ramen",
            80000,
            "Ramen dengan kuah pasta kacang kedelai fermentasi yang kaya rasa dan sedikit manis.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "4",
            "Spicy Tantanmen",
            90000,
            "Ramen pedas dengan kuah wijen dan topping daging cincang berbumbu pedas yang menggugah selera.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "5",
            "Tsukemen",
            95000,
            "Mie ramen dingin yang disajikan terpisah dengan kuah celup yang sangat kental dan kaya rasa.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "6",
            "Black Garlic Ramen",
            88000,
            "Ramen unik dengan tambahan minyak bawang hitam (Ma-yu) yang memberikan aroma smoky yang kuat.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "7",
            "Gyoza Panggang",
            45000,
            "Pangsit Jepang isi daging ayam dan sayuran yang dipanggang hingga renyah di satu sisi.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "8",
            "Chicken Karaage",
            50000,
            "Ayam goreng tepung ala Jepang yang juicy di dalam dan ekstra renyah di luar.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "9",
            "Edamame Shio",
            25000,
            "Kacang kedelai Jepang yang direbus dan ditaburi garam laut pilihan.",
            R.drawable.ramen.toString()
        ),
        MenuItem(
            "10",
            "Matcha Ice Cream",
            30000,
            "Es krim teh hijau otentik Jepang sebagai penutup yang menyegarkan.",
            R.drawable.ramen.toString()
        )
    )

    fun getMenuById(id: String): MenuItem? {
        return menuList.find { it.id == id }
    }
}
