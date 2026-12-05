package com.masirelm.app.ui.consult

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.masirelm.app.theme.NavyDark
import com.masirelm.app.theme.Teal500

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultFormScreen(
    navController: NavController,
    vm: ConsultViewModel = viewModel()
) {
    val uiState by vm.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "درخواست مشاوره رایگان",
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
    ) { padding ->

        if (uiState.submitted) {
            SuccessView()
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "🤝 یک مشاور اختصاصی با شما تماس می‌گیرد",
                    fontSize = 15.sp,
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )

                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = { vm.updateName(it) },
                    label = { Text("نام و نام خانوادگی (اختیاری)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = uiState.phone,
                    onValueChange = { vm.updatePhone(it) },
                    label = { Text("شماره تماس *") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = uiState.phoneError != null,
                    supportingText = uiState.phoneError?.let { { Text(it) } },
                    singleLine = true
                )

                Text(
                    text = "مقطع تحصیلی مد نظر:",
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )

                val levels = listOf("دیپلم", "فوق‌دیپلم", "لیسانس", "ارشد", "دکترا")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    levels.take(3).forEach { level ->
                        FilterChip(
                            selected = uiState.level == level,
                            onClick = { vm.updateLevel(level) },
                            label = { Text(level, fontSize = 12.sp) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    levels.drop(3).forEach { level ->
                        FilterChip(
                            selected = uiState.level == level,
                            onClick = { vm.updateLevel(level) },
                            label = { Text(level, fontSize = 12.sp) }
                        )
                    }
                }

                Text(
                    text = "ساعت تماس مناسب:",
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDirection = TextDirection.Rtl
                    )
                )

                val times = listOf("همین الان", "۱۰–۱۳", "۱۳–۱۶", "۱۶–۱۹", "۱۹–۲۲")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    times.forEach { time ->
                        FilterChip(
                            selected = uiState.callTime == time,
                            onClick = { vm.updateCallTime(time) },
                            label = { Text(time, fontSize = 11.sp) }
                        )
                    }
                }

                OutlinedTextField(
                    value = uiState.description,
                    onValueChange = { vm.updateDescription(it) },
                    label = { Text("توضیحات (اختیاری)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    maxLines = 4
                )

                Button(
                    onClick = { vm.submit() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Teal500),
                    enabled = !uiState.loading
                ) {
                    if (uiState.loading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    } else {
                        Text(
                            text = "ثبت درخواست مشاوره رایگان",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (uiState.error != null) {
                    Text(
                        text = uiState.error!!,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun SuccessView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "✅", fontSize = 64.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "درخواست شما ثبت شد!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = NavyDark,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "مشاور اختصاصی ما در اسرع وقت با شما تماس می‌گیرد.",
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            color = Color(0xFF64748B),
            style = MaterialTheme.typography.bodyMedium.copy(
                textDirection = TextDirection.Rtl
            )
        )
    }
}
