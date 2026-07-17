package com.example.pickleball

import androidx.room.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

enum class Page { SplashScreen, Landing, SignIn, SignUp, Facilities, OpenPlay, MyBookings, FacilityDetail, Shop, Admin, Messages }

@Entity(tableName = "users")
data class User(
    @PrimaryKey val email: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val password: String,
    val isAdmin: Boolean = false
)

@Entity(tableName = "facilities")
data class Facility(
    @PrimaryKey val id: Int,
    val name: String,
    val address: String,
    val city: String = "Davao City",
    val availability: String,
    val imageUrl: String,
    val isComingSoon: Boolean = false,
    val description: String = "",
    val courts: List<String> = emptyList(),
    val hasSpecialOffer: Boolean = false,
    val discount: String = ""
)

@Entity(tableName = "sessions")
data class Session(
    @PrimaryKey val id: Int,
    val day: String,
    val date: String,
    val month: String,
    val year: String,
    val facilityName: String,
    val court: String,
    val address: String,
    val time: String,
    val imageUrl: String,
    val status: String,
    val slots: String,
    val showDate: Boolean = false
)

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey val id: String,
    val courtName: String,
    val facilityName: String,
    val date: String,
    val time: String,
    var status: String,
    val imageUrl: String,
    val price: String = "P300.00",
    val statusUpdatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val price: String,
    val imageUrl: String,
    val rating: Float,
    val reviewCount: Int
)

data class ChatMessage(
    val text: String,
    val isFromMe: Boolean
)

class Converters {
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType)
    }
}
