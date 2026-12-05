package com.masirelm.app.ui.quiz

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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

data class QuizQuestion(val question: String, val options: List<String>)

val quizQuestions = listOf(
    QuizQuestion(
        "آخرین مدرک تحصیلی شما چیست؟",
        listOf("زیر دیپلم", "دیپلم", "فوق‌دیپلم", "لیسانس", "ارشد")
    ),
    QuizQuestion(
        "بزرگ‌ترین مانع ادامه تحصیل شما چیست؟",
        listOf("کار تمام‌وقت", "دوری از دانشگاه", "هزینه تحصیل", "مسئولیت خانوادگی", "ترس از کنکور")
    ),
    QuizQuestion(
        "به کدام مقطع می‌خواهید برسید؟",
        listOf("دیپلم", "فوق‌دیپلم", "لیسانس", "ارشد", "دکترا")
    ),
    QuizQuestion(
        "در هفته چقدر وقت برای تحصیل دارید؟",
        listOf("کمتر از ۵ ساعت", "۵ تا ۱۵ ساعت", "۱۵ تا ۳۰ ساعت", "بیشتر از ۳۰ ساعت")
    ),
    QuizQuestion(
        "در کدام کشور یا منطقه هستید؟",
        listOf("ایران — شهر بزرگ", "ایران — شهر کوچک", "خارج از ایران")
    )
)

@Composable
fun QuizScreen(navController: NavController) {
    var currentQ by remember { mutableIntStateOf(0) }
    var selectedAnswers by remember { mutableStateOf(listOf<String>()) }
    var showResult by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!showResult) {
            LinearProgressIndicator(
                progress = { (currentQ + 1f) / quizQuestions.size },
                modifier = Modifier.fillMaxWidth(),
                color = Teal500
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "سوال ${currentQ + 1} از ${quizQuestions.size}",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            AnimatedContent(
                targetState = currentQ,
                label = "quiz_anim"
            ) { qIndex ->
                val q = quizQuestions[qIndex]
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = q.question,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            textDirection = TextDirection.Rtl
                        )
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    q.options.forEach { option ->
                        OutlinedButton(
                            onClick = {
                                val newAnswers = selectedAnswers + option
                                selectedAnswers = newAnswers
                                if (currentQ < quizQuestions.size - 1) {
                                    currentQ++
                                } else {
                                    showResult = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = NavyDark
                            )
                        ) {
                            Text(
                                text = option,
                                fontSize = 15.sp,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Right
                            )
                        }
                    }
                }
            }
        } else {
            QuizResultView(
                answers = selectedAnswers,
                navController = navController
            )
        }
    }
}

@Composable
fun QuizResultView(answers: List<String>, navController: NavController) {
    val recommendation = when {
        answers.getOrNull(0) == "زیر دیپلم" ->
            "مسیر پیشنهادی: آموزش بزرگسالان و دیپلم معادل\n\nاین مسیر برای افرادی که سابقه تحصیلی ناقص دارند طراحی شده و بدون نیاز به کنکور قابل پیگیری است."
        answers.getOrNull(0) == "دیپلم" && answers.getOrNull(1) == "کار تمام‌وقت" ->
            "مسیر پیشنهادی: کارشناسی ناپیوسته مجازی یا پیام نور\n\nکلاس‌های غیرحضوری یا عصر، قابل جمع با کار تمام‌وقت."
        answers.getOrNull(0) == "فوق‌دیپلم" ->
            "مسیر پیشنهادی: کارشناسی ناپیوسته (فقط ۲ سال)\n\nبا مدرک فوق‌دیپلم می‌توانید مستقیماً وارد مقطع کارشناسی شوید."
        answers.getOrNull(0) == "لیسانس" ->
            "مسیر پیشنهادی: کارشناسی ارشد مجازی یا شبانه\n\nدانشگاه‌های متعددی دوره‌های ارشد را به صورت غیرحضوری ارائه می‌دهند."
        answers.getOrNull(2) == "خارج از ایران" ->
            "مسیر پیشنهادی: دانشگاه‌های بین‌المللی یا ایرانی با شعبه خارجی\n\nبسته به کشور محل سکونت گزینه‌های متفاوتی وجود دارد. مشاوره اختصاصی دقیق‌ترین راه است."
        else ->
            "مسیر پیشنهادی: مشاوره اختصاصی برای شرایط شما\n\nتیم ما با بررسی کامل شرایطتان بهترین مسیر قانونی را معرفی می‌کند."
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "🎯", fontSize = 56.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "نتیجه ارزیابی شما",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = NavyDark
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE6FAF8))
        ) {
            Text(
                text = recommendation,
                modifier = Modifier.padding(20.dp),
                fontSize = 15.sp,
                lineHeight = 26.sp,
                color = NavyDark,
                textAlign = TextAlign.Right,
                style = MaterialTheme.typography.bodyLarge.copy(
                    textDirection = TextDirection.Rtl
                )
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate(Routes.CONSULT) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Teal500)
        ) {
            Text(
                text = "🤝 مشاوره رایگان بگیرید",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
