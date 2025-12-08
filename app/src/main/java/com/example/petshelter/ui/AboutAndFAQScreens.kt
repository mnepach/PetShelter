package com.example.petshelter.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AboutScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),
                        Color(0xFFF1F8E9)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "🏠 О нашем приюте",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Наша миссия",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF388E3C),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Text(
                        text = "Мы спасаем бездомных животных и находим им любящие дома. Каждый питомец заслуживает второй шанс на счастливую жизнь.",
                        fontSize = 16.sp,
                        color = Color.DarkGray,
                        lineHeight = 24.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    InfoRow(icon = "📍", title = "Адрес", text = "г. Москва, ул. Доброты, д. 10")
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    InfoRow(icon = "📞", title = "Телефон", text = "+7 (495) 123-45-67")
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    InfoRow(icon = "📧", title = "Email", text = "info@petshelter.ru")
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    InfoRow(icon = "⏰", title = "Часы работы", text = "Пн-Вс: 9:00 - 18:00")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "💝 Как помочь?",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF6F00),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Text(
                        text = "• Стать волонтером\n• Сделать пожертвование\n• Взять питомца из приюта\n• Распространить информацию",
                        fontSize = 16.sp,
                        color = Color.DarkGray,
                        lineHeight = 28.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun InfoRow(icon: String, title: String, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 28.sp,
            modifier = Modifier.padding(end = 16.dp)
        )
        Column {
            Text(
                text = title,
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = text,
                fontSize = 16.sp,
                color = Color.DarkGray,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun FAQScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),
                        Color(0xFFF1F8E9)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "❓ Частые вопросы",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            FAQCard(
                question = "Как взять питомца из приюта?",
                answer = "Выберите питомца в приложении, нажмите 'Забрать питомца', заполните форму с вашими данными. Мы свяжемся с вами в течение 24 часов для организации встречи."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FAQCard(
                question = "Бесплатно ли взять питомца?",
                answer = "Да, все наши питомцы отдаются бесплатно. Они уже привиты, стерилизованы и готовы к новой жизни."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FAQCard(
                question = "Могу ли я вернуть питомца?",
                answer = "Мы понимаем, что иногда возникают непредвиденные обстоятельства. Вы можете вернуть питомца в течение 30 дней, если что-то пойдет не так."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FAQCard(
                question = "Нужна ли справка о доходах?",
                answer = "Нет, справка о доходах не требуется. Главное — искренняя любовь к животным и готовность заботиться о питомце."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FAQCard(
                question = "Можно ли взять несколько питомцев?",
                answer = "Конечно! Если у вас есть возможность обеспечить комфортные условия для нескольких питомцев, мы будем только рады."
            )

            Spacer(modifier = Modifier.height(16.dp))

            FAQCard(
                question = "Как стать волонтером?",
                answer = "Свяжитесь с нами по телефону +7 (495) 123-45-67 или напишите на info@petshelter.ru. Мы всегда рады новым помощникам!"
            )

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun FAQCard(question: String, answer: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = question,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF388E3C),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = answer,
                fontSize = 15.sp,
                color = Color.DarkGray,
                lineHeight = 22.sp
            )
        }
    }
}