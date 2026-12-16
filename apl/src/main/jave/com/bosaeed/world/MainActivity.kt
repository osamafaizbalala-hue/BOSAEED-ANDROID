
package com.bosaeed.world

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFFFF8E9)
private val Orange = Color(0xFFFFA726)
private val Green = Color(0xFF388E68)
private val Purple = Color(0xFF8063B5)
private val Dark = Color(0xFF303044)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BosaeedApp()
            }
        }
    }
}

@Composable
fun BosaeedApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = Cream,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                val tabs = listOf(
                    "الرئيسية" to Icons.Default.Home,
                    "الصور" to Icons.Default.PhotoLibrary,
                    "العبارات" to Icons.Default.FormatQuote,
                    "الألعاب" to Icons.Default.SportsEsports
                )

                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(item.second, contentDescription = item.first)
                        },
                        label = { Text(item.first) }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> GalleryScreen()
                2 -> QuotesScreen()
                3 -> GamesScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "أهلًا بكم في",
                    color = Dark,
                    fontSize = 16.sp
                )
                Text(
                    "عالم بوسعيد",
                    color = Green,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Text("😂", fontSize = 42.sp)
        }

        Spacer(Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = Orange
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("😂", fontSize = 65.sp)
                Text(
                    "قام قعد!",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
                Text(
                    "هنا تبدأ المتعة والمواقف المضحكة",
                    color = Color.White,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "اكتشف عالم بوسعيد",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = Dark
        )

        Spacer(Modifier.height(12.dp))

        val sections = listOf(
            Triple("معرض الصور", "📸", Green),
            Triple("عبارات بوسعيد", "💬", Purple),
            Triple("ألعاب وتحديات", "🎮", Orange),
            Triple("لحظات لا تُنسى", "🤣", Color(0xFFDB7181))
        )

        sections.forEach { section ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Row(
                    modifier = Modifier.padding(17.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(section.second, fontSize = 30.sp)
                    Spacer(Modifier.width(15.dp))
                    Text(
                        section.first,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = section.third
                    )
                }
            }
        }
    }
}

@Composable
fun GalleryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            "معرض بوسعيد 📸",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Green
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "ستظهر هنا صور بوسعيد، وسنضيف إمكانية اختيار الصور من الهاتف في مرحلة لاحقة.",
            fontSize = 16.sp,
            color = Dark
        )
        Spacer(Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.White, RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📷", fontSize = 65.sp)
                Text("معرض الصور بانتظار صور بوسعيد")
            }
        }
    }
}

@Composable
fun QuotesScreen() {
    val quotes = listOf(
        "قام قعد 😂",
        "بوسعيد حاضر في كل مكان!",
        "لا تسأل عن السر، اسأل عن بوسعيد!",
        "الضحكة تبدأ من هنا 🤣"
    )
    var index by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("عبارات بوسعيد 💬", fontSize = 27.sp, color = Purple)
        Spacer(Modifier.height(30.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text(
                quotes[index],
                modifier = Modifier.padding(30.dp),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Dark
            )
        }
        Spacer(Modifier.height(25.dp))
        Button(
            onClick = { index = (index + 1) % quotes.size },
            colors = ButtonDefaults.buttonColors(containerColor = Purple)
        ) {
            Text("العبارة التالية")
        }
    }
}

@Composable
fun GamesScreen() {
    var score by remember { mutableIntStateOf(0) }
    var question by remember { mutableIntStateOf(0) }

    val questions = listOf(
        "هل بوسعيد بطل عالم قام قعد؟",
        "هل عالم بوسعيد عالم عادي؟",
        "هل الضحك ممنوع هنا؟"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("تحديات بوسعيد 🎮", fontSize = 27.sp, color = Green)
        Spacer(Modifier.height(25.dp))
        Text("النقاط: $score", fontSize = 20.sp, color = Dark)
        Spacer(Modifier.height(25.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                questions[question],
                modifier = Modifier.padding(25.dp),
                fontSize = 22.sp,
                textAlign = TextAlign.Center,
                color = Dark
            )
        }
        Spacer(Modifier.height(25.dp))
        Button(
            onClick = {
                score++
                question = (question + 1) % questions.size
            },
            colors = ButtonDefaults.buttonColors(containerColor = Green)
        ) {
            Text("أكيد نعم 😂")
        }
        TextButton(
            onClick = {
                score = 0
                question = 0
            }
        ) {
            Text("إعادة اللعبة")
        }
    }
}
