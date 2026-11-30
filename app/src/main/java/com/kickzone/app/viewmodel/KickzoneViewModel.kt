package com.kickzone.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.kickzone.app.data.KickzoneRepository
import com.kickzone.app.model.Booking
import com.kickzone.app.model.BookingStatus
import com.kickzone.app.model.Pitch
import com.kickzone.app.model.UserProfile
import kotlin.random.Random

class KickzoneViewModel : ViewModel() {

    var isLoggedIn by mutableStateOf(false)
        private set

    val registeredUsers = mutableStateListOf<UserProfile>(
        KickzoneRepository.initialUser
    )

    var currentUser by mutableStateOf(KickzoneRepository.initialUser)
        private set

    val allPitches = KickzoneRepository.pitches

    var searchQuery by mutableStateOf("")
    var selectedCategory by mutableStateOf("الكل")

    private val _bookings = mutableStateListOf<Booking>().apply {
        addAll(KickzoneRepository.initialBookings)
    }
    val bookings: List<Booking> get() = _bookings

    var selectedPitch by mutableStateOf<Pitch?>(null)
        private set

    // Booking flow state matching video
    var selectedDate by mutableStateOf("2026-10-30")
    var selectedTimeSlot by mutableStateOf("06:00 م")
    var selectedDuration by mutableStateOf(1)
    var selectedPaymentMethod by mutableStateOf("دفع نقدًا في الملعب")

    val filteredPitches: List<Pitch>
        get() = allPitches.filter { pitch ->
            val matchesQuery = searchQuery.isBlank() ||
                    pitch.name.contains(searchQuery, ignoreCase = true) ||
                    pitch.district.contains(searchQuery, ignoreCase = true) ||
                    pitch.city.contains(searchQuery, ignoreCase = true)
            val matchesCategory = selectedCategory == "الكل" || pitch.type.contains(selectedCategory)
            matchesQuery && matchesCategory
        }

    fun isEmailRegistered(email: String): Boolean {
        val target = email.trim()
        if (target.isBlank()) return false
        return registeredUsers.any { it.email.trim().equals(target, ignoreCase = true) }
    }

    fun registerUser(name: String, phone: String, city: String, email: String): Boolean {
        if (isEmailRegistered(email)) {
            return false
        }
        val newUser = UserProfile(
            name = name.ifBlank { "لاعب جديد" },
            phone = phone.ifBlank { "01000000000" },
            email = email.ifBlank { "user@kickzone.eg" },
            favoritePosition = city.ifBlank { "القاهرة، مصر" },
            points = 50
        )
        registeredUsers.add(newUser)
        currentUser = newUser
        isLoggedIn = true
        return true
    }

    fun loginUser(emailOrPhone: String) {
        val target = emailOrPhone.trim()
        val existing = registeredUsers.find {
            it.email.trim().equals(target, ignoreCase = true) ||
            it.phone.trim() == target
        }
        if (existing != null) {
            currentUser = existing
        } else {
            val newUser = UserProfile(
                name = "لاعب مسجل",
                phone = if (!target.contains("@")) target else "01000000000",
                email = if (target.contains("@")) target else "user@kickzone.eg",
                favoritePosition = "القاهرة، مصر",
                points = 50
            )
            registeredUsers.add(newUser)
            currentUser = newUser
        }
        isLoggedIn = true
    }

    fun logout() {
        isLoggedIn = false
    }

    fun selectPitchForDetails(pitchId: String) {
        selectedPitch = allPitches.find { it.id == pitchId }
        selectedPitch?.availableSlots?.firstOrNull()?.let {
            selectedTimeSlot = it
        }
        selectedDuration = 1
    }

    fun confirmBooking(): Booking? {
        val pitch = selectedPitch ?: return null
        val total = pitch.pricePerHour * selectedDuration + 25
        val newBooking = Booking(
            id = "KZ-${Random.nextInt(10000, 99999)}",
            pitchId = pitch.id,
            pitchName = pitch.name,
            pitchLocation = pitch.district,
            date = selectedDate,
            timeSlot = selectedTimeSlot,
            durationHours = selectedDuration,
            totalPrice = total,
            paymentMethod = selectedPaymentMethod,
            status = BookingStatus.UPCOMING
        )
        _bookings.add(0, newBooking)
        return newBooking
    }

    fun cancelBooking(bookingId: String) {
        val index = _bookings.indexOfFirst { it.id == bookingId }
        if (index != -1) {
            _bookings.removeAt(index)
        }
    }
}
