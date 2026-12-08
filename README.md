# KICKZONE

An Android app for booking five-a-side and seven-a-side football pitches: find a pitch, see its price, rating and free slots, pick a date, time and duration, choose how to pay, and get a booking code.

Kotlin and Jetpack Compose (Material 3), MVVM, single-activity Navigation Compose graph. Arabic interface, right to left, dark theme with an electric-lime accent.

## What it does

- **Sign up or log in.** Name, phone, city and email; an email that is already registered is rejected.
- **Browse pitches.** Five sample pitches in Cairo, Giza, Alexandria and Tanta, with search by name or city and filters for كل / خماسي / سباعي.
- **Pitch details.** Turf type, price per hour, rating and review count, amenities, and the free time slots.
- **Book.** Pick a date, a time slot, one or two hours, and a payment method: cash at the pitch, e-wallet (Vodafone Cash / InstaPay) or bank card. The total is the pitch price times the hours plus a 25 EGP booking fee.
- **Booking ticket.** Confirming creates a booking with a `KZ-#####` code and takes you to My Bookings.
- **My bookings.** Upcoming, completed and cancelled, with cancel on an upcoming booking.
- **Profile.** Name, email, phone, home area, currency (EGP) and points.

## Stack

| | |
|---|---|
| Language | Kotlin 2.0.20 |
| UI | Jetpack Compose, Material 3 (BOM 2024.09.03) |
| Navigation | Navigation Compose 2.8.2 |
| State | ViewModel with Compose state (lifecycle-viewmodel-compose 2.8.6) |
| Build | AGP 8.5.2, Gradle 8.7, Java 17 |
| SDK | minSdk 24, targetSdk 35, compileSdk 35 |

## Screens

Splash (1.5s) → Auth → Home → Pitch details → Booking → My bookings → Profile. A bottom bar with الرئيسية / حجوزاتي / حسابي shows on Home, My Bookings and Profile.

## Project layout

```
app/src/main/java/com/kickzone/app/
  MainActivity.kt                  single activity, sets the theme and the nav graph
  model/Models.kt                  Pitch, Booking, BookingStatus, UserProfile
  data/KickzoneRepository.kt       sample pitches, bookings and the starting user
  viewmodel/KickzoneViewModel.kt   search, filters, auth, booking and cancel state
  navigation/KickzoneNavGraph.kt   routes and the bottom bar
  ui/screens/                      Splash, Auth, Home, PitchDetails, BookingCheckout, MyBookings, Profile
  ui/components/PitchCard.kt       the pitch card used on Home
  ui/theme/                        colours and the Material 3 theme
```

## Run it

You need JDK 17 and the Android SDK. Android Studio (Ladybug or newer) installs both.

```sh
git clone https://github.com/yousefelbiayle/KickzoneApp.git
cd KickzoneApp
./gradlew assembleDebug     # APK lands in app/build/outputs/apk/debug/
```

Or open the folder in Android Studio and run the `app` configuration on a device or emulator running Android 7.0 (API 24) or newer.

The repo ships the Gradle wrapper for 8.7, so no Gradle install is needed.

## Notes

- All data is local sample data in `KickzoneRepository`. There is no backend and nothing is saved between launches: registering, booking and cancelling change in-memory state only.
- The UI is Arabic and forces RTL layout in `KickzoneTheme`.
