package com.example.personalcolor_dj

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 필요한 색상 정의 (다른 파일에 정의되어 있어도 안전을 위해 추가)
val AutumnPrimaryColor = Color(0xFFC8773C)
val TextDarkColor = Color(0xFF2C1A0E)
val TextBrownColor = Color(0xFF9B7E62)

@Composable
fun ResultScreenContent(onRetry: () -> Unit) {
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFFDFAF7)) // 배경색 추가
    ) {
        // 1. 상단 결과 요약
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AutumnPrimaryColor)
                .padding(vertical = 40.dp, horizontal = 24.dp)
        ) {
            Text(
                text = "당신은 '가을 웜톤'입니다 🍂",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // 2. 상세 결과 섹션
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "추천 컬러 팔레트",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = TextDarkColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 팔레트 예시 (그리드 대용)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(4) { index ->
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(
                                when(index) {
                                    0 -> Color(0xFF743210)
                                    1 -> Color(0xFFA0522D)
                                    2 -> Color(0xFFCD853F)
                                    else -> Color(0xFFDEB887)
                                },
                                shape = RoundedCornerShape(8.dp)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // 3. 이메일 입력 섹션
            Text(
                text = "결과를 이메일로 보내드릴까요?",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = TextDarkColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("example@mail.com") },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AutumnPrimaryColor,
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* TODO: 전송 로직 */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TextDarkColor),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("이메일로 전송하기", color = Color.White)
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = onRetry,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("다시 테스트하기", color = TextBrownColor)
            }
        }
    }
}