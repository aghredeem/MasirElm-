package com.masirelm.app.ui.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.masirelm.app.theme.NavyDark
import com.masirelm.app.theme.Teal500
import com.masirelm.app.ui.navigation.Routes

// شماره واتساپ را اینجا بنویسید، بدون + و بدون صفر اول. مثال: 989121234567
// تا وقتی خالی است، دکمه واتساپ نمایش داده نمی‌شود.
private const val WHATSAPP_NUMBER = ""

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "🎓 مسیر علم",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Teal500,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "رفع موانع تحصیلی | از دیپلم تا دکترا",
                fontSize = 16.sp,
                color = Color(0xFF64748B),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FeatureCard(Modifier.weight(1f), "رایگان", "مشاوره اولیه")
                FeatureCard(Modifier.weight(1f), "شخصی", "نقشه راه")
                FeatureCard(Modifier.weight(1f), "دیپلم تا دکترا", "پوشش مقاطع")
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate(Routes.CONSULT) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Teal500)
            ) {
                Text("📞 مشاوره رایگان بگیرید", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { navController.navigate(Routes.QUIZ) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Teal500)
            ) {
                Text("🎯 وضعیت تحصیلی خود را بسنجید", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(onClick = { navController.navigate(Routes.ABOUT) }) {
                Text("درباره مسیر علم", color = Teal500, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "موانع رایج تحصیل",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NavyDark,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Right
            )

            Spacer(modifier = Modifier.height(12.dp))

            val obstacles = listOf(
                "⚡ تعارض کار و تحصیل",
                "📚 دوری از دانشگاه",
                "💰 مشکلات مالی",
                "🏠 مسئولیت‌های خانوادگی",
                "📋 ابهام در قوانین و ثبت‌نام"
            )

            obstacles.forEach { item ->
                ObstacleRow(text = item) {
                    navController.navigate(Routes.OBSTACLES)
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(80.dp))
        }

        if (WHATSAPP_NUMBER.isNotBlank()) {
            FloatingActionButton(
                onClick = {
                    val message = Uri.encode("سلام، می‌خواهم مشاوره رایگان تحصیلی بگیرم")
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://wa.me/$WHATSAPP_NUMBER?text=$message")
                    )
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                containerColor = Color(0xFF25D366),
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Filled.Call,
                    contentDescription = "واتساپ",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    modifier: Modifier = Modifier,
    value: String,
    label: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE6FAF8))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Teal500,
                textAlign = TextAlign.Center
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = Color(0xFF64748B),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ObstacleRow(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(1.dp)
            .clip(RoundedCornerShape(12.dp))
            .then(Modifier)
            .padding(16.dp),
        fontSize = 15.sp,
        color = NavyDark,
        textAlign = TextAlign.Right,
        style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Rtl)
    )
}
