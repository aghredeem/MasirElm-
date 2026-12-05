package com.masirelm.app.ui.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "درباره مسیر علم",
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
                .padding(18.dp)
        ) {
            Text(
                text = "🎓 مسیر علم",
                modifier = Modifier.fillMaxWidth(),
                color = Teal500,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "از موانع تحصیلی تا یک مسیر روشن و قانونی",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF64748B),
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            AboutSection(
                title = "ما چه کاری انجام می‌دهیم؟",
                body = "مسیر علم یک خدمت مشاوره تحصیلی برای فارسی‌زبانان است. شرایط تحصیلی، شغلی و خانوادگی شما بررسی می‌شود تا مسیرهای قانونی و قابل‌اثبات ادامه تحصیل متناسب با وضعیتتان معرفی شوند."
            )

            AboutSection(
                title = "مشاوره شخصی‌سازی‌شده",
                body = "برای همه افراد یک نسخه ثابت ارائه نمی‌کنیم. سوابق تحصیلی، کشور محل سکونت، زمان آزاد، مسئولیت‌های خانوادگی و هدف نهایی شما در پیشنهاد مسیر در نظر گرفته می‌شود."
            )

            AboutSection(
                title = "خدمات ما",
                body = "بررسی موانع ادامه تحصیل، معرفی دوره‌های قانونی و منعطف، راهنمایی درباره شرایط ثبت‌نام، کمک به مقایسه گزینه‌ها و تدوین نقشه راه شخصی از خدمات اصلی مسیر علم هستند."
            )

            Text(
                text = "فرآیند دریافت مشاوره",
                modifier = Modifier.fillMaxWidth(),
                color = NavyDark,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Right,
                style = MaterialTheme.typography.titleLarge.copy(
                    textDirection = TextDirection.Rtl
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProcessStep(
                number = "۱",
                title = "ثبت درخواست رایگان",
                description = "شماره تماس و مقطع موردنظر خود را ثبت کنید."
            )

            ProcessStep(
                number = "۲",
                title = "تماس مشاور",
                description = "مشاور شرایط و موانع اصلی شما را بررسی می‌کند."
            )

            ProcessStep(
                number = "۳",
                title = "دریافت نقشه راه",
                description = "مسیرهای مناسب و قانونی متناسب با شرایطتان معرفی می‌شوند."
            )

            ProcessStep(
                number = "۴",
                title = "پیگیری مسیر",
                description = "در صورت انتخاب خدمات تکمیلی، مراحل بعدی با شما پیگیری می‌شود."
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE6FAF8)
                )
            ) {
                Text(
                    text = "این اپ هیچ‌گونه مدرک جعلی، مدرک بدون تحصیل یا خدمات غیرقانونی ارائه نمی‌کند. پیشنهادها باید بر اساس مقررات رسمی مؤسسه آموزشی و کشور مربوطه بررسی شوند.",
                    modifier = Modifier.padding(18.dp),
                    color = NavyDark,
                    fontSize = 14.sp,
                    lineHeight = 23.sp,
                    textAlign = TextAlign.Right,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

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
                    text = "درخواست مشاوره رایگان",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun AboutSection(
    title: String,
    body: String
) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth(),
        color = NavyDark,
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Right,
        style = MaterialTheme.typography.titleLarge.copy(
            textDirection = TextDirection.Rtl
        )
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = body,
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF475569),
        fontSize = 15.sp,
        lineHeight = 25.sp,
        textAlign = TextAlign.Right,
        style = MaterialTheme.typography.bodyMedium.copy(
            textDirection = TextDirection.Rtl
        )
    )

    Spacer(modifier = Modifier.height(24.dp))
}

@Composable
private fun ProcessStep(
    number: String,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    modifier = Modifier.fillMaxWidth(),
                    color = NavyDark,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Right,
                    style = MaterialTheme.typography.titleMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF64748B),
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Right,
                    style = MaterialTheme.typography.bodySmall.copy(
                        textDirection = TextDirection.Rtl
                    )
                )
            }

            Card(
                shape = RoundedCornerShape(50),
                colors = CardDefaults.cardColors(
                    containerColor = Teal500
                )
            ) {
                Text(
                    text = number,
                    modifier = Modifier.padding(
                        horizontal = 13.dp,
                        vertical = 8.dp
                    ),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
