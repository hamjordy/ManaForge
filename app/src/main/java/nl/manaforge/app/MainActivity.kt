package nl.manaforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF0A1020)
private val Panel = Color(0xFF151F35)
private val Violet = Color(0xFF9B7BFF)
private val Cyan = Color(0xFF51D6E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ManaForgeApp() }
    }
}

@Composable
private fun ManaForgeApp() {
    var selected by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Violet,
            secondary = Cyan,
            background = Night,
            surface = Panel
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF111A31), Night)))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "MANAFORGE",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp
                    )
                    Text("PLAY • TRACK • MASTER", color = Cyan, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Surface(color = Panel, shape = RoundedCornerShape(14.dp)) {
                    Text(
                        "AD-FREE",
                        color = Cyan,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                "Jouw volgende game begint hier",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            FeatureCard("LIFE COUNTER", "Houd levens en spelstatus bij", "FASE 2")
            FeatureCard("LIVE SCANNER", "Herken kaarten met je camera", "IN ONTWIKKELING")
            FeatureCard("COLLECTIE & DECKS", "Beheer kaarten en bouw decks", "IN ONTWIKKELING")

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("Home", "Counter", "Scanner", "Collectie").forEach { item ->
                    FilterChip(
                        selected = selected == item,
                        onClick = { selected = item },
                        label = { Text(item, fontSize = 10.sp) }
                    )
                }
            }
            Text("Fase 1 • Designfundament", color = Color.Gray, fontSize = 11.sp)
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, status: String) {
    Surface(
        color = Panel.copy(alpha = 0.96f),
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Text(subtitle, color = Color.LightGray, fontSize = 12.sp)
            }
            Text(status, color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
