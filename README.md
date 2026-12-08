# KICKZONE

تطبيق أندرويد لحجز ملاعب الكورة الخماسي والسباعي: تلاقي ملعب، تشوف سعره وتقييمه والمواعيد الفاضية، تختار التاريخ والوقت ومدة اللعب، تدفع، وتاخد كود الحجز.

مكتوب بـ Kotlin و Jetpack Compose (Material 3)، على معمارية MVVM، بشاشة واحدة وشبكة تنقل Navigation Compose. الواجهة عربي من اليمين للشمال، بثيم غامق ولمسة أخضر ليموني.

## بيعمل إيه

- **حساب جديد أو دخول.** الاسم والهاتف والمدينة والبريد؛ والبريد المسجل قبل كده بيترفض.
- **تصفح الملاعب.** خمس ملاعب تجريبية في القاهرة والجيزة والإسكندرية وطنطا، مع بحث بالاسم أو المدينة وفلاتر الكل / خماسي / سباعي.
- **تفاصيل الملعب.** نوع النجيل، سعر الساعة، التقييم وعدد المراجعات، المرافق، والمواعيد الفاضية.
- **الحجز.** تختار تاريخ وموعد ومدة ساعة أو ساعتين وطريقة الدفع: كاش في الملعب، محفظة إلكترونية (فودافون كاش / إنستاباي)، أو بطاقة بنكية. الإجمالي سعر الساعة في عدد الساعات زائد ٢٥ جنيه رسوم حجز.
- **تذكرة الحجز.** التأكيد بيعمل حجز بكود `KZ-#####` وبيوديك على حجوزاتي.
- **حجوزاتي.** قادمة وسابقة وملغاة، مع إلغاء للحجز القادم.
- **حسابي.** الاسم والبريد والهاتف والمنطقة الأساسية والعملة (الجنيه المصري) والنقاط.

## التقنيات

| | |
|---|---|
| اللغة | Kotlin 2.0.20 |
| الواجهة | Jetpack Compose و Material 3 (BOM 2024.09.03) |
| التنقل | Navigation Compose 2.8.2 |
| الحالة | ViewModel مع حالة Compose (lifecycle-viewmodel-compose 2.8.6) |
| البناء | AGP 8.5.2 و Gradle 8.7 و Java 17 |
| الـ SDK | minSdk 24 و targetSdk 35 و compileSdk 35 |

## الشاشات

Splash (ثانية ونص) ثم الدخول، الرئيسية، تفاصيل الملعب، الحجز، حجوزاتي، وحسابي. وشريط سفلي بـ الرئيسية / حجوزاتي / حسابي بيظهر في الرئيسية وحجوزاتي وحسابي.

## هيكل المشروع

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

## التشغيل

محتاج JDK 17 و Android SDK. Android Studio (Ladybug أو أحدث) بيثبت الاتنين.

```sh
git clone https://github.com/yousefelbiayle/KickzoneApp.git
cd KickzoneApp
./gradlew assembleDebug     # APK lands in app/build/outputs/apk/debug/
```

أو افتح الفولدر في Android Studio وشغّل إعداد `app` على جهاز أو محاكي أندرويد 7.0 (API 24) أو أحدث.

المشروع فيه Gradle wrapper لإصدار 8.7، فمش محتاج تنزّل Gradle بنفسك.

## ملاحظات

- كل البيانات تجريبية ومحلية في `KickzoneRepository`. مفيش سيرفر ومفيش حفظ بين التشغيلات: التسجيل والحجز والإلغاء بيغيّروا حالة في الذاكرة بس.
- الواجهة عربي وبتفرض اتجاه RTL في `KickzoneTheme`.
