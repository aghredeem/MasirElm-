package com.masirelm.app.ui.obstacles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.masirelm.app.theme.NavyDark
import com.masirelm.app.theme.Teal500
import com.masirelm.app.ui.navigation.Routes

data class EducationObstacle(
    val icon: String,
    val title: String,
    val description: String,
    val solutions: List<String>
)

private val obstacles = listOf(
    EducationObstacle(
        icon = "💼",
        title = "تعارض کار و تحصیل",
        description = "اگر به‌دلیل ساعات کاری امکان حضور منظم در کلاس‌ها را ندارید، می‌توانید مسیرهای منعطف‌تر را بررسی کنید.",
        solutions = listOf(
            "دوره‌های مجازی و آموزش الکترونیکی",
            "دانشگاه‌ها و دوره‌های دارای کلاس عصر",
            "دوره‌های پاره‌وقت و برنامه‌های منعطف",
            "تنظیم نقشه راه متناسب با ساعات کاری"
        )
    ),
    EducationObstacle(
        icon = "📍",
        title = "دوری از دانشگاه",
        description = "فاصله جغرافیایی نباید تنها دلیل توقف مسیر تحصیلی شما باشد.",
        solutions = listOf(
            "بررسی دوره‌های آنلاین معتبر",
            "بررسی دانشگاه‌های نزدیک محل سکونت",
            "انتخاب دوره‌های دارای حضور محدود",
            "بررسی ضوابط انتقال یا مهمانی دانشجو"
        )
    ),
    EducationObstacle(
        icon = "⏰",
        title = "کمبود وقت",
        description = "افراد شاغل یا دارای مسئولیت خانوادگی به برنامه‌ای نیاز دارند که با زندگی روزمره آن‌ها هماهنگ باشد.",
        solutions = listOf(
            "انتخاب تعداد واحد متناسب در هر ترم",
            "استفاده از کلاس‌های غیرحضوری",
            "برنامه‌ریزی هفتگی واقع‌بینانه",
            "انتخاب دوره‌های دارای زمان‌بندی منعطف"
        )
    ),
    EducationObstacle(
        icon = "🏠",
        title = "مسئولیت‌های خانوادگی",
        description = "مراقبت از فرزند یا اعضای خانواده ممکن است حضور مستمر در دانشگاه را دشوار کند.",
        solutions = listOf(
            "دوره‌های مجازی یا ترکیبی",
            "کلاس‌های آخر هفته یا عصر",
            "کاهش تعداد واحدهای هر ترم",
            "تنظیم برنامه تحصیلی بلندمدت"
        )
    ),
    EducationObstacle(
        icon = "📄",
        title = "ابهام در قوانین و ثبت‌نام",
        description = "شرایط پذیرش، مدارک موردنیاز و ضوابط دانشگاه‌ها ممکن است پیچیده یا متغیر باشند.",
        solutions = listOf(
            "بررسی شرایط پذیرش رسمی دانشگاه",
            "تهیه فهرست مدارک موردنیاز",
            "مقایسه مسیرهای قانونی موجود",
            "دریافت مشاوره متناسب با سوابق تحصیلی"
        )
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObstaclesScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "موانع تحصیلی و راه‌حل‌ها",
                        style = MaterialTheme.typography.titleMedium.copy(
                            textDirection = TextDirection.Rtl
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "بازگشت"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "مانع اصلی خود را پیدا کنید و مسیرهای قانونی و عملی متناسب با شرایطتان را بررسی کنید.",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF64748B),
                fontSize = 15.sp,
                textAlign = TextAlign.Right,
                style = MaterialTheme.typography.bodyMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            obstacles.forEach { obstacle ->
                ObstacleCard(obstacle)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.navigate(Routes.CONSULT) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Teal500
                )
            ) {
                Text(
                    text = "دریافت مشاوره رایگان",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun ObstacleCard(obstacle: EducationObstacle) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = "${obstacle.icon} ${obstacle.title}",
                modifier = Modifier.fillMaxWidth(),
                color = NavyDark,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Right,
                style = MaterialTheme.typography.titleMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = obstacle.description,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF64748B),
                fontSize = 14.sp,
                lineHeight = 24.sp,
                textAlign = TextAlign.Right,
                style = MaterialTheme.typography.bodyMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            obstacle.solutions.forEach { solution ->
                Text(
                    text = "• $solution",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    color = NavyDark,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Right,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )
            }
        }
    }
}
