package com.kickzone.app.data

import com.kickzone.app.model.Booking
import com.kickzone.app.model.BookingStatus
import com.kickzone.app.model.Pitch
import com.kickzone.app.model.UserProfile

object KickzoneRepository {

    val initialUser = UserProfile(
        name = "لاعب جديد",
        phone = "01000000000",
        email = "user@kickzone.eg",
        favoritePosition = "القاهرة، مصر",
        points = 50
    )

    val pitches = listOf(
        Pitch(
            id = "p1",
            name = "ملعب كامب نو المعادي",
            district = "المعادي، دجلة، القاهرة",
            city = "القاهرة",
            type = "خماسي",
            turfType = "نجيل صناعي 5G",
            pricePerHour = 450,
            rating = 4.8,
            reviewsCount = 120,
            amenities = listOf("إضاءة ليلية", "غرف تغيير ملابس", "كافيه", "موقف سيارات"),
            description = "ملعب خماسي ممتاز بأرضية نجيل صناعي عالية الجودة وموقع متميز بالمعادي.",
            availableSlots = listOf("06:00 م", "08:00 م", "10:00 م"),
            isFeatured = true
        ),
        Pitch(
            id = "p2",
            name = "ستاد الفرسان الإسكندرية",
            district = "سموحة، الإسكندرية",
            city = "الإسكندرية",
            type = "سباعي",
            turfType = "نجيل صناعي ممتاز",
            pricePerHour = 420,
            rating = 4.7,
            reviewsCount = 95,
            amenities = listOf("إضاءة ليلية LED", "كافيه", "استراحة"),
            description = "ملعب سباعي مجهز بالكامل في منطقة سموحة الهادئة.",
            availableSlots = listOf("06:00 م", "08:00 م", "10:00 م"),
            isFeatured = true
        ),
        Pitch(
            id = "p3",
            name = "ملعب جولدن جول مدينة نصر",
            district = "شارع الطيران، مدينة نصر، القاهرة",
            city = "القاهرة",
            type = "خماسي",
            turfType = "نجيل صناعي تركي",
            pricePerHour = 480,
            rating = 4.9,
            reviewsCount = 150,
            amenities = listOf("إضاءة ليلية", "غرف ملابس", "شاور", "كافيه"),
            description = "أحد أشهر ملاعب مدينة نصر بمواصفات ممتازة وإضاءة ليلية خالية من الظلال.",
            availableSlots = listOf("06:00 م", "08:00 م", "10:00 م"),
            isFeatured = false
        ),
        Pitch(
            id = "p4",
            name = "مجمع الأبطال أكتوبر",
            district = "الحي المتميز، 6 أكتوبر، الجيزة",
            city = "الجيزة",
            type = "خماسي",
            turfType = "نجيل صناعي مطاطي",
            pricePerHour = 550,
            rating = 4.8,
            reviewsCount = 88,
            amenities = listOf("إضاءة ليلية", "موقف سيارات", "كافيه"),
            description = "مجمع ملاعب متكامل بأكتوبر وخدمات ترفيهية ممتازة.",
            availableSlots = listOf("06:00 م", "08:00 م", "10:00 م"),
            isFeatured = true
        ),
        Pitch(
            id = "p5",
            name = "ستاد طنطا الرياضي",
            district = "شارع البحر، طنطا، الغربية",
            city = "طنطا",
            type = "سباعي",
            turfType = "نجيل صناعي ممتاز",
            pricePerHour = 320,
            rating = 4.6,
            reviewsCount = 60,
            amenities = listOf("إضاءة ليلية", "غرف تغيير ملابس"),
            description = "ملعب سباعي في قلب طنطا بشارع البحر.",
            availableSlots = listOf("06:00 م", "08:00 م", "10:00 م"),
            isFeatured = false
        )
    )

    val initialBookings = listOf(
        Booking(
            id = "KZ-78286",
            pitchId = "p4",
            pitchName = "مجمع الأبطال أكتوبر",
            pitchLocation = "الحي المتميز، 6 أكتوبر، الجيزة",
            date = "2026-10-30",
            timeSlot = "06:00 م",
            durationHours = 1,
            totalPrice = 575,
            paymentMethod = "دفع نقدًا في الملعب",
            status = BookingStatus.UPCOMING
        ),
        Booking(
            id = "KZ-55421",
            pitchId = "p1",
            pitchName = "ملعب كامب نو المعادي",
            pitchLocation = "المعادي، دجلة، القاهرة",
            date = "2026-10-30",
            timeSlot = "08:00 م",
            durationHours = 1,
            totalPrice = 475,
            paymentMethod = "دفع نقدًا في الملعب",
            status = BookingStatus.UPCOMING
        ),
        Booking(
            id = "KZ-10293",
            pitchId = "p3",
            pitchName = "أرينا الشيخ زايد الرياضي",
            pitchLocation = "الشيخ زايد، الجيزة",
            date = "2026-10-15",
            timeSlot = "07:00 م",
            durationHours = 2,
            totalPrice = 1225,
            paymentMethod = "بطاقة بنكية",
            status = BookingStatus.COMPLETED
        )
    )
}
