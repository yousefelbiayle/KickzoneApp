package com.kickzone.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kickzone.app.ui.theme.*
import com.kickzone.app.viewmodel.KickzoneViewModel

@Composable
fun ProfileScreen(
    viewModel: KickzoneViewModel,
    onLogout: () -> Unit
) {
    val user = viewModel.currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MatteBlack)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(CircleShape)
                .background(NeonGreen),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = MatteBlack,
                modifier = Modifier.size(52.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(text = user.name, color = TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(text = user.email, color = TextSecondary, fontSize = 14.sp)
        Text(text = user.phone, color = TextSecondary, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth().border(1.dp, BorderSubtle, RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = CardDark),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(text = "الملاعب المحفوظة في المفضلة: 0", color = TextPrimary, fontSize = 14.sp)
                HorizontalDivider(color = BorderSubtle)
                Text(text = "المنطقة الأساسية: ${user.favoritePosition}", color = TextPrimary, fontSize = 14.sp)
                HorizontalDivider(color = BorderSubtle)
                Text(text = "العملة: الجنيه المصري (EGP)", color = NeonGreen, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OwnerBannerCard()

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CardDark, contentColor = TextPrimary),
            border = androidx.compose.foundation.BorderStroke(1.dp, BorderSubtle)
        ) {
            Text("تسجيل الخروج", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}
