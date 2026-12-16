package com.example.portfoliocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val Panel = Color(0xFF1B2940)
private val Cyan = Color(0xFF55D6BE)
private val Muted = Color(0xFFB7C4D8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PortfolioTheme {
                PortfolioScreen()
            }
        }
    }
}

@Composable
fun PortfolioTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            secondary = Color(0xFF8EA7FF),
            background = Navy,
            surface = Panel,
            onPrimary = Navy,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}

data class Project(
    val title: String,
    val description: String,
    val tech: String
)

private val projects = listOf(
    Project("Task Manager", "Vazifalarni yaratish, tahrirlash va bajarilgan deb belgilash uchun mobil ilova.", "Kotlin • Jetpack Compose"),
    Project("Weather App", "Ob-havo ma’lumotlarini sodda va chiroyli interfeysda ko‘rsatadigan loyiha.", "Kotlin • API"),
    Project("Shop UI", "Mahsulotlar katalogi va mahsulot tafsilotlari uchun zamonaviy dizayn.", "Jetpack Compose • Material 3")
)

@Composable
fun PortfolioScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF101827), Color(0xFF172A3D), Color(0xFF101827))
                )
            ),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item { HeaderSection() }
        item { AboutSection() }
        item { SkillsSection() }
        item { SectionTitle("Mening loyihalarim", "Amaliy ishlarimdan namunalar") }
        items(projects) { ProjectCard(it) }
        item { ContactSection() }
        item {
            Text(
                "© 2026 • My Portfolio",
                color = Muted,
                fontSize = 12.sp,
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(listOf(Color(0xFF263F5C), Color(0xFF1A2C43)))
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(104.dp)
                .clip(CircleShape)
                .background(Cyan),
            contentAlignment = Alignment.Center
        ) {
            Text("E", color = Navy, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.height(18.dp))
        Text("ELDORBEK", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
        Text("Android Developer", color = Cyan, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Text(
            "Kotlin va Jetpack Compose yordamida zamonaviy Android ilovalar yarataman.",
            color = Muted,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AssistChip(onClick = {}, label = { Text("Kotlin") })
            AssistChip(onClick = {}, label = { Text("Compose") })
            AssistChip(onClick = {}, label = { Text("UI/UX") })
        }
    }
}

@Composable
fun SectionTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
fun AboutSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("Men haqimda", "Qisqacha tanishuv")
        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                "Men dasturlashga qiziquvchi Android developer man. Toza kod yozish, qulay interfeys yaratish va yangi texnologiyalarni o‘rganishni yoqtiraman. Maqsadim — foydalanuvchilar uchun foydali mobil ilovalar ishlab chiqish.",
                modifier = Modifier.padding(18.dp),
                color = Muted,
                lineHeight = 23.sp
            )
        }
    }
}

@Composable
fun SkillsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("Ko‘nikmalar", "Ishlatadigan texnologiyalarim")
        val skills = listOf("Kotlin" to 0.85f, "Jetpack Compose" to 0.80f, "Material Design 3" to 0.75f, "Git / GitHub" to 0.60f)
        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                skills.forEach { (name, level) ->
                    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(name, fontWeight = FontWeight.SemiBold)
                            Text("${(level * 100).toInt()}%", color = Cyan, fontSize = 13.sp)
                        }
                        LinearProgressIndicator(
                            progress = { level },
                            modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape),
                            color = Cyan,
                            trackColor = Color(0xFF34445B)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProjectCard(project: Project) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Work, contentDescription = null, tint = Cyan)
                Spacer(Modifier.width(10.dp))
                Text(project.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Text(project.description, color = Muted, lineHeight = 21.sp)
            Text(project.tech, color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun ContactSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("Bog‘lanish", "Men bilan aloqaga chiqing")
        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ContactRow(Icons.Default.Email, "Email", "eldorbek@example.com")
                ContactRow(Icons.Default.Phone, "Telefon", "+998 90 123 45 67")
                ContactRow(Icons.Default.Language, "Telegram / Portfolio", "@username")
            }
        }
    }
}

@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(Color(0xFF29435A)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Cyan)
        }
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, color = Muted, fontSize = 12.sp)
            Text(value, fontWeight = FontWeight.SemiBold)
        }
    }
}
