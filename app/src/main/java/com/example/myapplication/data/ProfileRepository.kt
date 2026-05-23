package com.example.myapplication.data

import android.content.Context
import android.content.SharedPreferences

class ProfileRepository(private val context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("restaurant_prefs", Context.MODE_PRIVATE)

    fun getRestaurantName(): String = prefs.getString("name", "Ramen Ichiban") ?: "Ramen Ichiban"
    fun getAddress(): String = prefs.getString("address", "Little Tokyo, Blok M, Jakarta Selatan") ?: "Little Tokyo, Blok M, Jakarta Selatan"
    fun getDescription(): String = prefs.getString("description", "Ramen Ichiban menyajikan kelezatan ramen otentik Jepang dengan resep turun-temurun. Kaldu kami dimasak selama 12 jam untuk menghasilkan cita rasa yang mendalam dan memuaskan.") ?: "Ramen Ichiban menyajikan kelezatan ramen otentik Jepang dengan resep turun-temurun. Kaldu kami dimasak selama 12 jam untuk menghasilkan cita rasa yang mendalam dan memuaskan."
    fun getOpenHours(): String = prefs.getString("open_hours", "10:00 - 22:00") ?: "10:00 - 22:00"

    fun saveProfile(name: String, address: String, description: String, openHours: String) {
        prefs.edit().apply {
            putString("name", name)
            putString("address", address)
            putString("description", description)
            putString("open_hours", openHours)
            apply()
        }
    }
}
