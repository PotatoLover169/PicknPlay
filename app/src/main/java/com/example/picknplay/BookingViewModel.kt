package com.example.pickleball

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class BookingViewModel(private val bookingDao: BookingDao) : ViewModel() {

    val uiBookingList = mutableStateListOf<Booking>()

    fun loadAllBookings() {
        viewModelScope.launch {
            bookingDao.getAllBookings().collect { bookingsFromDb ->
                uiBookingList.clear()
                uiBookingList.addAll(bookingsFromDb)
            }
        }
    }

    fun insertBooking(newBooking: Booking) {
        viewModelScope.launch {
            bookingDao.insertBooking(newBooking)
        }
    }
}
