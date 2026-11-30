package com.kickzone.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kickzone.app.model.BookingStatus
import com.kickzone.app.ui.theme.*
import com.kickzone.app.viewmodel.KickzoneViewModel

@Composable
fun MyBookingsScreen(viewModel: KickzoneViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MatteBlack)
            .padding(16.dp)
    ) {
        Text(
            text = "حجوزاتي",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            items(viewModel.bookings) { booking ->
                val isUpcoming = booking.status == BookingStatus.UPCOMING

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = booking.pitchName,
                                color = TextPrimary,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = booking.status.label,
                                color = if (isUpcoming) NeonGreen else TextSecondary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "الموعد: ${booking.date} | ${booking.timeSlot} (${booking.durationHours} ساعة)",
                            color = TextSecondary,
                            fontSize = 13.sp
                        )

                        Text(
                            text = "طريقة الدفع: ${booking.paymentMethod}",
                            color = TextSecondary,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "الإجمالي: ${booking.totalPrice} ج.م",
                                color = NeonGreen,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )

                            if (isUpcoming) {
                                Button(
                                    onClick = { viewModel.cancelBooking(booking.id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed, contentColor = TextPrimary),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Text("إلغاء الحجز", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
