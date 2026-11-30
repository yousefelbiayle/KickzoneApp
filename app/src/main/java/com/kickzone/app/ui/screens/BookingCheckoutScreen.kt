package com.kickzone.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kickzone.app.ui.theme.*
import com.kickzone.app.viewmodel.KickzoneViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingCheckoutScreen(
    viewModel: KickzoneViewModel,
    onBack: () -> Unit,
    onBookingConfirmed: () -> Unit
) {
    val pitch = viewModel.selectedPitch ?: viewModel.allPitches.first()
    val dates = listOf("2026-10-30", "2026-10-31", "2026-11-01")
    val timeSlots = listOf("06:00 م", "08:00 م", "10:00 م")
    val durations = listOf("1 ساعة", "2 ساعة")
    val paymentMethods = listOf(
        "دفع نقدًا في الملعب",
        "محفظة إلكترونية (فودافون كاش / إنستاباي)",
        "بطاقة بنكية"
    )

    var isConfirmed by remember { mutableStateOf(false) }
    var confirmedCode by remember { mutableStateOf("KZ-78286") }

    if (isConfirmed) {
        // Success View matching video frame 050
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MatteBlack)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(NeonGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = MatteBlack,
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "تم الحجز بنجاح!",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "كود الحجز: $confirmedCode",
                color = NeonGreen,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = CardDark),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, BorderSubtle, RoundedCornerShape(16.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = pitch.name,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "الموعد: ${viewModel.selectedDate} | ${viewModel.selectedTimeSlot} (${viewModel.selectedDuration} ساعة)",
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "طريقة الدفع: ${viewModel.selectedPaymentMethod}",
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "الإجمالي المدفوع: 575 ج.م",
                        color = NeonGreen,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = onBookingConfirmed,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeonGreen, contentColor = MatteBlack),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("عرض حجوزاتي", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderSubtle),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("العودة للرئيسية", fontSize = 15.sp)
            }
        }
    } else {
        Scaffold(
            containerColor = MatteBlack,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "تحديد الموعد والدفع",
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع", tint = TextPrimary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MatteBlack)
                )
            },
            bottomBar = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MatteBlack)
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("الإجمالي شامل الرسوم:", color = TextSecondary, fontSize = 14.sp)
                        Text("575 جنيه مصري", color = NeonGreen, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            val created = viewModel.confirmBooking()
                            if (created != null) {
                                confirmedCode = created.id
                            }
                            isConfirmed = true
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonGreen, contentColor = MatteBlack),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("تأكيد الحجز", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                // Select Date Section matching video
                Column {
                    Text("اختر تاريخ الحجز:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(dates) { date ->
                            val selected = viewModel.selectedDate == date
                            FilterChip(
                                selected = selected,
                                onClick = { viewModel.selectedDate = date },
                                label = { Text(date) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SurfaceElevated,
                                    selectedLabelColor = TextPrimary,
                                    containerColor = CardDark,
                                    labelColor = TextSecondary
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = BorderSubtle,
                                    selectedBorderColor = NeonGreen
                                )
                            )
                        }
                    }
                }

                // Select Time Slot
                Column {
                    Text("اختر التوقيت:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(timeSlots) { slot ->
                            val selected = viewModel.selectedTimeSlot == slot
                            FilterChip(
                                selected = selected,
                                onClick = { viewModel.selectedTimeSlot = slot },
                                label = { Text(slot) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SurfaceElevated,
                                    selectedLabelColor = TextPrimary,
                                    containerColor = CardDark,
                                    labelColor = TextSecondary
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = BorderSubtle,
                                    selectedBorderColor = NeonGreen
                                )
                            )
                        }
                    }
                }

                // Select Duration
                Column {
                    Text("مدة اللعب:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(durations) { dur ->
                            val selected = (dur == "${viewModel.selectedDuration} ساعة")
                            FilterChip(
                                selected = selected,
                                onClick = { viewModel.selectedDuration = if (dur.contains("1")) 1 else 2 },
                                label = { Text(dur) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SurfaceElevated,
                                    selectedLabelColor = TextPrimary,
                                    containerColor = CardDark,
                                    labelColor = TextSecondary
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = BorderSubtle,
                                    selectedBorderColor = NeonGreen
                                )
                            )
                        }
                    }
                }

                // Select Payment Method
                Column {
                    Text("طريقة الدفع التجريبية:", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    paymentMethods.forEach { method ->
                        val selected = viewModel.selectedPaymentMethod == method
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { viewModel.selectedPaymentMethod = method },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = method,
                                color = TextPrimary,
                                fontSize = 15.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                            )
                            RadioButton(
                                selected = selected,
                                onClick = { viewModel.selectedPaymentMethod = method },
                                colors = RadioButtonDefaults.colors(selectedColor = NeonGreen)
                            )
                        }
                    }
                }
            }
        }
    }
}
