package com.example.personalcolor_dj

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.personalcolor_dj.ui.theme.PersonalcolordjTheme
import com.example.personalcolor_dj.ui.theme.TextBrown

// --- 테마 색상 정의 (React 코드 기반) ---

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PersonalcolordjTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                Scaffold(
                    modifier = Modifier.fillMaxSize(), // Scaffold가 화면 전체 차지
                    bottomBar = {
                        if (currentRoute != "analyzing") {
                            BottomNavBar(currentRoute) { route ->
                                navController.navigate(route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    },
                    containerColor = Color.White // 배경을 흰색으로 고정
                ) { innerPadding ->
                    // 핵심: 기존의 Card(width(375.dp)...) 부분을 지우고 아래 Box만 남깁니다.
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding) // 네비게이션 바가 가리지 않게 패딩 적용
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.fillMaxSize() // NavHost도 꽉 채우기
                        ) {
                            composable("home") { HomeScreenContent { navController.navigate("camera") } }
                            composable("camera") { CameraScreenContent(onBack = { navController.popBackStack() }, onCapture = { navController.navigate("analyzing") }) }
                            composable("analyzing") { AnalyzingScreenContent { navController.navigate("result") } }
                            composable("result") { ResultScreenContent { navController.navigate("home") } }
                        }
                    }
                }
            }
        }
    }
}

// --- UI 구성 요소 ---

@Composable
fun BottomNavBar(currentRoute: String?, onNavigate: (String) -> Unit) {
    NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
        val navItems = listOf(
            Triple("home", "🏠", "홈"),
            Triple("result", "🎨", "결과"),
            Triple("camera", "📷", "진단"),
            Triple("profile", "👤", "프로필")
        )
        navItems.forEach { (route, icon, label) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = { if (route != "profile") onNavigate(route) },
                icon = { Text(icon, fontSize = 20.sp) },
                label = { Text(label, fontSize = 10.sp, fontWeight = if (currentRoute == route) FontWeight.Bold else FontWeight.Normal) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AutumnPrimary,
                    selectedTextColor = AutumnPrimary,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun HomeScreenContent(onStart: () -> Unit) {
    // 패드에서는 전체 화면을 다 쓰면서 내부 요소들이 골고루 퍼지게 함
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // 1. 상단 그라데이션 영역 (높이를 조금 더 확보)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color(0xFFFDF6EF), Color(0xFFF5E8D8))))
                .padding(horizontal = 28.dp, vertical = 60.dp) // 세로 패딩 증가
        ) {
            Text("AI PERSONAL COLOR", color = AutumnPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text("나만의 퍼스널\n컬러를 찾아보세요", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = TextDark, lineHeight = 42.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text("AI 얼굴 분석으로 정확한 계절 컬러 유형과\n맞춤 팔레트를 추천해 드려요.", fontSize = 16.sp, color = Color(0xFF7A5C3E))

            Spacer(modifier = Modifier.height(32.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                val seasons = listOf("봄" to "🌸", "여름" to "🌊", "가을" to "🍂", "겨울" to "❄️")
                val seasonColors = listOf(Color(0xFFFFE5D0), Color(0xFFD0E8FF), Color(0xFFE8D0B0), Color(0xFFD0D8E8))
                seasons.forEachIndexed { i, (name, emoji) ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(seasonColors[i], RoundedCornerShape(16.dp)) // 곡률 증가
                            .padding(vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(emoji, fontSize = 24.sp)
                        Text(name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextDark.copy(alpha = 0.7f))
                    }
                }
            }
        }

        // --- 중간 여백 조절 (패드에서 너무 붙지 않게) ---
        Spacer(modifier = Modifier.height(20.dp))

        // 2. 진단 방법 섹션
        Column(modifier = Modifier.padding(28.dp)) {
            Text("진단 방법", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Spacer(modifier = Modifier.height(24.dp))

            val steps = listOf(
                Triple("📸", "사진 촬영", "가이드라인에 맞춰 얼굴을 맞춰주세요"),
                Triple("🔬", "AI 분석", "피부톤과 언더톤을 정밀하게 분석해요"),
                Triple("🎨", "결과 확인", "맞춤 컬러 팔레트와 추천을 받아보세요")
            )
            steps.forEach { (icon, title, desc) ->
                Row(modifier = Modifier.padding(bottom = 30.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(50.dp).background(Color(0xFFFDF0E6), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                        Text(icon, fontSize = 22.sp)
                    }
                    Spacer(modifier = Modifier.width(18.dp))
                    Column {
                        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                        Text(desc, fontSize = 14.sp, color = TextBrown)
                    }
                }
            }
        }

        // --- 핵심 수정: 하단 버튼을 바닥 쪽으로 밀어내기 위해 가변 스페이서 추가 ---
        // 이 부분이 패드의 남는 하얀 부분을 채워주는 역할을 합니다.
        // 다만 verticalScroll과 함께 쓸 때는 효과가 적을 수 있어
        // 패딩과 고정 높이를 적절히 배분했습니다.

        Spacer(modifier = Modifier.weight(1f))

        // 3. 시작 버튼 영역
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 40.dp)
        ) {
            Button(
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp), // 버튼 높이 키움
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AutumnPrimary),
                elevation = ButtonDefaults.buttonElevation(8.dp)
            ) {
                Text("진단 시작하기 →", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Text("무료 · 1분 소요 · 개인정보 저장 없음", modifier = Modifier.fillMaxWidth().padding(top = 14.dp), textAlign = TextAlign.Center, fontSize = 12.sp, color = Color(0xFFC4A882))
        }
    }
}

@Composable
fun CameraScreenContent(onBack: () -> Unit, onCapture: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF1A1A1A))) {
        Text("카메라 영역 (CameraX 연결 필요)", color = Color.Gray, modifier = Modifier.align(Alignment.Center))
        IconButton(onClick = onBack, modifier = Modifier.padding(16.dp)) {
            Text("←", color = Color.White, fontSize = 24.sp)
        }
        Button(
            onClick = onCapture,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 40.dp).size(72.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
            Box(modifier = Modifier.fillMaxSize().background(AutumnPrimary, RoundedCornerShape(50)))
        }
    }
}

// --- Preview (필요한 것만 유지) ---
@Preview(showBackground = true, name = "홈 화면(네비 포함) 미리보기", widthDp = 375, heightDp = 812)
@Composable
fun HomeWithNavPreview() {
    com.example.personalcolor_dj.ui.theme.PersonalcolordjTheme {
        // Scaffold를 입혀줘야 네비게이션 바가 보입니다.
        Scaffold(
            bottomBar = {
                BottomNavBar(currentRoute = "home", onNavigate = {})
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                HomeScreenContent(onStart = {})
            }
        }
    }
}

@Preview(showBackground = true, name = "결과 화면 미리보기", widthDp = 375, heightDp = 812)
@Composable
fun ResultWithNavPreview() {
    com.example.personalcolor_dj.ui.theme.PersonalcolordjTheme {
        Scaffold(
            bottomBar = {
                BottomNavBar(currentRoute = "result", onNavigate = {})
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                ResultScreenContent(onRetry = {})
            }
        }
    }
}