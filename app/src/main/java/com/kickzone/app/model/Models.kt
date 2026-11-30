package com.kickzone.app.model

data class Pitch(
    val id: String,
    val name: String,
    val district: String,
    val city: String,
    val type: String, // "خماسي", "سباعي"
    val turfType: String,
    val pricePerHour: Int,
    val rating: Double,
    val reviewsCount: Int,
    val amenities: List<String>,
    val description: String,
    val availableSlots: List<String>,
    val isFeatured: Boolean = false
)

data class Booking(
    val id: String,
    val pitchId: String,
    val pitchName: String,
    val pitchLocation: String,
    val date: String,
    val timeSlot: String,
    val durationHours: Int,
    val totalPrice: Int,
    val paymentMethod: String,
    val status: BookingStatus
)

enum class BookingStatus(val label: String) {
    UPCOMING("قادمة"),
    COMPLETED("سابقة"),
    CANCELLED("ملغاة")
}

data class UserProfile(
    val name: String,
    val phone: String,
    val email: String,
    val favoritePosition: String,
    val points: Int
)
