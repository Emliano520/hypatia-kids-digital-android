package mx.hypatiakids.digital

import android.content.Intent
import android.os.Bundle
import androidx.core.net.toUri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mx.hypatiakids.digital.data.HypatiaContent
import mx.hypatiakids.digital.data.ScienceSection
import mx.hypatiakids.digital.ui.theme.DeepGreen
import mx.hypatiakids.digital.ui.theme.DinoGreen
import mx.hypatiakids.digital.ui.theme.HypatiaKidsTheme
import mx.hypatiakids.digital.ui.theme.Paper
import mx.hypatiakids.digital.ui.theme.SkyBlue
import mx.hypatiakids.digital.ui.theme.VolcanoOrange

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HypatiaKidsTheme {
                HypatiaApp(onOpenWebsite = { openWebsite() })
            }
        }
    }

    private fun openWebsite() {
        startActivity(Intent(Intent.ACTION_VIEW, HypatiaContent.websiteUrl.toUri()))
    }
}

@Composable
private fun HypatiaApp(onOpenWebsite: () -> Unit) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onSection = { navController.navigate("section/$it") },
                onCredits = { navController.navigate("credits") },
            )
        }
        composable(
            route = "section/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType }),
        ) { entry ->
            val section = HypatiaContent.sections.first { it.id == entry.arguments?.getString("id") }
            SectionScreen(
                section = section,
                onBack = { navController.popBackStack() },
                onPlay = { navController.navigate("instructions") },
                onWebsite = onOpenWebsite,
            )
        }
        composable("instructions") {
            InstructionsScreen(
                onBack = { navController.popBackStack() },
                onStart = { navController.navigate("game") },
            )
        }
        composable("game") {
            GameScreen(
                onExit = { navController.popBackStack("home", false) },
                onWebsite = onOpenWebsite,
            )
        }
        composable("credits") {
            CreditsScreen(onBack = { navController.popBackStack() })
        }
    }
}

@Composable
private fun HomeScreen(onSection: (String) -> Unit, onCredits: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Paper),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text("HYPATIA KIDS", color = DinoGreen, fontWeight = FontWeight.Black)
            Text("Explora la ciencia", fontSize = 38.sp, lineHeight = 40.sp, fontWeight = FontWeight.Black, color = DeepGreen)
            Text("Cinco caminos para descubrir dinosaurios, fósiles y la vida que nos rodea.", modifier = Modifier.padding(top = 8.dp))
        }
        items(HypatiaContent.sections) { section ->
            SectionCard(section = section, onClick = { onSection(section.id) })
        }
        item {
            TextButton(onClick = onCredits, modifier = Modifier.fillMaxWidth()) {
                Text("Acerca del proyecto y créditos")
            }
        }
    }
}

@Composable
private fun SectionCard(section: ScienceSection, onClick: () -> Unit) {
    val accent = Color(section.accent)
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = accent),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(section.icon, fontSize = 42.sp, modifier = Modifier.padding(end = 14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(section.eyebrow.uppercase(), color = if (section.id == "ciencia-viva") DeepGreen else Color.White, fontSize = 11.sp, fontWeight = FontWeight.Black)
                Text(section.title, color = if (section.id == "ciencia-viva") DeepGreen else Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                Text(section.summary, color = if (section.id == "ciencia-viva") DeepGreen else Color.White)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SectionScreen(section: ScienceSection, onBack: () -> Unit, onPlay: () -> Unit, onWebsite: () -> Unit) {
    Scaffold(topBar = { HypatiaTopBar(section.title, onBack) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Paper).padding(padding),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().background(Color(section.accent), RoundedCornerShape(28.dp)).padding(24.dp),
                    contentAlignment = Alignment.Center,
                ) { Text(section.icon, fontSize = 96.sp) }
            }
            item {
                Text(section.eyebrow.uppercase(), color = Color(section.accent), fontWeight = FontWeight.Black)
                Text(section.title, fontSize = 34.sp, lineHeight = 36.sp, fontWeight = FontWeight.Black, color = DeepGreen)
                Text(section.detail, modifier = Modifier.padding(top = 12.dp), fontSize = 18.sp, lineHeight = 27.sp)
            }
            item {
                if (section.hasGame) {
                    PrimaryButton("Jugar: Arma el dinosaurio", onPlay)
                } else {
                    PrimaryButton("Aprender más en el sitio web", onWebsite)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun InstructionsScreen(onBack: () -> Unit, onStart: () -> Unit) {
    Scaffold(topBar = { HypatiaTopBar("Arma el dinosaurio", onBack) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().background(Paper).padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text("🧩", fontSize = 92.sp)
            Text("¡Arma tres dinosaurios!", textAlign = TextAlign.Center, fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.Black, color = DeepGreen)
            Text("Elige la pieza correcta para completar cada dinosaurio y descubre un dato curioso al terminar cada ronda.", textAlign = TextAlign.Center, fontSize = 18.sp, modifier = Modifier.padding(vertical = 24.dp))
            PrimaryButton("Comenzar", onStart)
        }
    }
}

@Composable
private fun GameScreen(onExit: () -> Unit, onWebsite: () -> Unit) {
    var roundIndex by remember { mutableIntStateOf(0) }
    var selectedPiece by remember { mutableStateOf<String?>(null) }
    var completed by remember { mutableStateOf(false) }
    var showFinish by remember { mutableStateOf(false) }
    val round = HypatiaContent.rounds[roundIndex]

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Paper),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onExit) { Text("Salir") }
                Spacer(Modifier.weight(1f))
                Text("Ronda ${roundIndex + 1} de 3", color = DinoGreen, fontWeight = FontWeight.Black)
            }
        }
        if (showFinish) {
            item { FinishCard(onWebsite = onWebsite, onExit = onExit) }
        } else {
            item {
                Text(round.name, fontSize = 32.sp, fontWeight = FontWeight.Black, color = DeepGreen)
                Text(round.clue, fontSize = 17.sp)
            }
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().height(210.dp).background(SkyBlue.copy(alpha = .35f), RoundedCornerShape(28.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(if (completed) round.icon else "❓", fontSize = 110.sp)
                }
            }
            if (completed) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE9F8E9))) {
                        Column(Modifier.padding(20.dp)) {
                            Text("¡Muy bien! Armado correctamente.", color = DeepGreen, fontSize = 22.sp, fontWeight = FontWeight.Black)
                            Text(round.fact, modifier = Modifier.padding(top = 10.dp), fontSize = 17.sp)
                        }
                    }
                }
                item {
                    PrimaryButton(if (roundIndex == 2) "Terminar expedición" else "Siguiente dinosaurio") {
                        if (roundIndex == 2) showFinish = true else {
                            roundIndex++
                            selectedPiece = null
                            completed = false
                        }
                    }
                }
            } else {
                items(round.pieces) { piece ->
                    Card(
                        onClick = {
                            selectedPiece = piece
                            completed = piece == round.correctPiece
                        },
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                selectedPiece != piece -> Color.White
                                piece == round.correctPiece -> Color(0xFFDDF4DF)
                                else -> Color(0xFFFFE8DC)
                            },
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(piece, modifier = Modifier.padding(18.dp), fontWeight = FontWeight.Bold, fontSize = 18.sp) }
                }
                if (selectedPiece != null && !completed) {
                    item { Text("Esa pieza no encaja todavía. ¡Observa la pista e intenta otra vez!", color = VolcanoOrange, fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}

@Composable
private fun FinishCard(onWebsite: () -> Unit, onExit: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF2C2)), shape = RoundedCornerShape(28.dp)) {
        Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🏆", fontSize = 88.sp)
            Text("¡Explorador completado!", textAlign = TextAlign.Center, fontSize = 32.sp, fontWeight = FontWeight.Black, color = DeepGreen)
            Text("Armaste tres dinosaurios y descubriste datos increíbles. ¿Quieres continuar la aventura científica?", textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 18.dp))
            PrimaryButton("Visitar sitio web", onWebsite)
            TextButton(onClick = onExit) { Text("Volver al menú") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreditsScreen(onBack: () -> Unit) {
    Scaffold(topBar = { HypatiaTopBar("Acerca del proyecto", onBack) }) { padding ->
        Column(Modifier.fillMaxSize().background(Paper).padding(padding).padding(24.dp)) {
            Text("Hypatia Kids Digital", fontSize = 34.sp, fontWeight = FontWeight.Black, color = DeepGreen)
            Text("Ecosistema educativo inspirado en la propuesta de divulgación científica de Hypatia Kids.", fontSize = 18.sp, modifier = Modifier.padding(vertical = 18.dp))
            Text("Este prototipo móvil forma parte de un proyecto de estadías profesionales y tiene al Museo de Ciencias de Morelos como interesado de dominio.")
            Spacer(Modifier.height(18.dp))
            Text("Contenido, desarrollo e instituciones", fontWeight = FontWeight.Black, color = DinoGreen)
            Text("Los créditos nominales y atribuciones definitivas se incorporarán antes de la publicación del MVP.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HypatiaTopBar(title: String, onBack: () -> Unit) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Black) },
        navigationIcon = { TextButton(onClick = onBack) { Text("← Volver") } },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = SkyBlue.copy(alpha = .28f)),
    )
}

@Composable
private fun PrimaryButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = VolcanoOrange),
        modifier = Modifier.fillMaxWidth().height(54.dp),
    ) { Text(label, fontWeight = FontWeight.Black, fontSize = 16.sp) }
}
