package com.example.personalcolor_dj

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// 디자인에 필요한 컬러 직접 선언 (에러 방지)
val AutumnPrimary = Color(0xFFC8773C)
val BackgroundBeige = Color(0xFFFDFAF7)
val TextDark = Color(0xFF2C1A0E)

@Composable
fun AnalyzingScreenContent(onComplete: () -> Unit) { // 이름 일치 확인
    var progress by remember { mutableStateOf(0f) }
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(3000),
        label = "progress"
    )

    LaunchedEffect(Unit) {
        progress = 1f
        delay(3500) // 3.5초 후 결과 화면으로
        onComplete()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundBeige),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(150.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                // 배경 원
                drawCircle(
                    color = Color(0xFFF0E0CC),
                    style = Stroke(width = 8.dp.toPx())
                )
                // 차오르는 게이지
                drawArc(
                    color = AutumnPrimary,
                    startAngle = -90f,
                    sweepAngle = 360 * animatedProgress,
                    useCenter = false,
                    style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            Text(
                text = "${(animatedProgress * 100).toInt()}%",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = AutumnPrimary
            )
        }
        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "AI가 피부톤을 분석 중입니다...",
            color = TextDark,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}