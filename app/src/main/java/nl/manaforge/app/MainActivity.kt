package nl.manaforge.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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

private data class PlayerState(val name: String, val life: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ManaForgeApp() }
    }
}

@Composable
private fun ManaForgeApp() {
    var selected by remember { mutableStateOf("Home") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Violet, secondary = Cyan, background = Night, surface = Panel)) {
        if (selected == "Counter") {
            LifeCounterScreen(onBack = { selected = "Home" })
        } else {
            Column(
                modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF111A31), Night))).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("MANAFORGE", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Text("PLAY • TRACK • MASTER", color = Cyan, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    Surface(color = Panel, shape = RoundedCornerShape(14.dp)) {
                        Text("AD-FREE", color = Cyan, modifier = Modifier.padding(12.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text("Jouw volgende game begint hier", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                FeatureCard("LIFE COUNTER", "2–6 spelers • levens • undo", "NU BESCHIKBAAR", Modifier.fillMaxWidth()) { selected = "Counter" }
                FeatureCard("LIVE SCANNER", "Herken kaarten met je camera", "IN ONTWIKKELING", Modifier.fillMaxWidth()) {}
                FeatureCard("COLLECTIE & DECKS", "Beheer kaarten en bouw decks", "IN ONTWIKKELING", Modifier.fillMaxWidth()) {}
                Spacer(Modifier.weight(1f))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Home", "Counter", "Scanner", "Collectie").forEach { item ->
                        FilterChip(selected = selected == item, onClick = { if (item == "Counter" || item == "Home") selected = item }, label = { Text(item, fontSize = 10.sp) })
                    }
                }
                Text("Fase 2 • Life Counter", color = Color.Gray, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun LifeCounterScreen(onBack: () -> Unit) {
    var playerCount by remember { mutableIntStateOf(2) }
    var commanderMode by remember { mutableStateOf(true) }
    val startLife = if (commanderMode) 40 else 20
    var players by remember { mutableStateOf(List(2) { PlayerState("Speler ${it + 1}", startLife) }) }
    var history by remember { mutableStateOf<List<List<PlayerState>>>(emptyList()) }

    fun saveAndChange(index: Int, delta: Int) {
        history = (history + listOf(players)).takeLast(50)
        players = players.mapIndexed { i, player -> if (i == index) player.copy(life = player.life + delta) else player }
    }
    fun resetGame() {
        history = (history + listOf(players)).takeLast(50)
        players = List(playerCount) { PlayerState("Speler ${it + 1}", startLife) }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF111A31), Night))).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("‹ TERUG", color = Cyan) }
            Spacer(Modifier.weight(1f))
            Text("LIFE COUNTER", color = Color.White, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Spelers", color = Color.LightGray)
            (2..6).forEach { count ->
                FilterChip(selected = playerCount == count, onClick = {
                    playerCount = count
                    history = emptyList()
                    players = List(count) { PlayerState("Speler ${it + 1}", startLife) }
                }, label = { Text("$count") })
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Commander (40 levens)", color = Color.White, modifier = Modifier.weight(1f))
            Switch(checked = commanderMode, onCheckedChange = { enabled ->
                commanderMode = enabled
                history = (history + listOf(players)).takeLast(50)
                players = players.map { it.copy(life = if (enabled) 40 else 20) }
            })
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(if (playerCount <= 2) 2 else 2),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(players.indices.toList()) { index ->
                val player = players[index]
                Surface(color = Panel, shape = RoundedCornerShape(20.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(player.name.uppercase(), color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(player.life.toString(), color = if (player.life <= 0) Color(0xFFFF6B7A) else Color.White, fontSize = 42.sp, fontWeight = FontWeight.Black)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            FilledTonalButton(onClick = { saveAndChange(index, -1) }, contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)) { Text("−", fontSize = 22.sp) }
                            FilledTonalButton(onClick = { saveAndChange(index, 1) }, contentPadding = PaddingValues(horizontal = 13.dp, vertical = 7.dp)) { Text("+", fontSize = 22.sp) }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            TextButton(onClick = { saveAndChange(index, -5) }) { Text("−5", color = Color.LightGray) }
                            TextButton(onClick = { saveAndChange(index, 5) }) { Text("+5", color = Color.LightGray) }
                        }
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { if (history.isNotEmpty()) { players = history.last(); history = history.dropLast(1) } },
                enabled = history.isNotEmpty(),
                modifier = Modifier.weight(1f)
            ) { Text("↶ Ongedaan") }
            Button(onClick = { resetGame() }, modifier = Modifier.weight(1f)) { Text("Nieuw spel") }
        }
        Text("Startlevens: $startLife • wijzigingen onthouden: ${history.size}", color = Color.Gray, fontSize = 10.sp)
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, status: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(onClick = onClick, modifier = modifier, color = Panel.copy(alpha = 0.96f), shape = RoundedCornerShape(20.dp), tonalElevation = 4.dp) {
        Row(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Text(subtitle, color = Color.LightGray, fontSize = 12.sp)
            }
            Text(status, color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
