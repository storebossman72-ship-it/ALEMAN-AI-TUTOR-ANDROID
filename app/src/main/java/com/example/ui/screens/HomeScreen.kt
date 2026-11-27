package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.Modulo0Content
import com.example.domain.model.PedagogicalPhase
import com.example.ui.ProgressSummaryUiState
import com.example.ui.components.GermanFlagAccentBar
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.WarmBorder

@Composable
fun HomeScreen(
    progressState: ProgressSummaryUiState,
    onEnterClassroom: () -> Unit,
    onOpenRoadmap: () -> Unit,
    onOpenNotebook: () -> Unit,
    onOpenProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Encabezado oficial de la academia
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    GermanFlagAccentBar()
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "ALEMAN-AI-TUTOR",
                        style = MaterialTheme.typography.labelMedium,
                        color = AcademicCrimson,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Academia Digital de Alemán",
                        style = MaterialTheme.typography.displaySmall,
                        color = ObsidianBlack
                    )
                    Text(
                        text = "Explicaciones tan claras como para un niño de cinco años, con rigor académico para adultos desde Módulo 0 hasta C2.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Hero Card con ilustración generada
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(164.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_academy_hero),
                                contentDescription = "Pabellón digital de la academia de alemán",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                ObsidianBlack.copy(alpha = 0.88f),
                                                ObsidianBlack.copy(alpha = 0.45f),
                                                Color.Transparent
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Surface(
                                    color = AcademicCrimson,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "MÓDULO 0 ACTIVO",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = "Pronombres personales",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = "ich · du · er · sie · es · wir · ihr · sie · Sie",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BrushedGold
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Progreso en la unidad",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                                Text(
                                    text = "${(progressState.overallProgress * 100).toInt()}%",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BrushedGold
                                )
                            }
                            LinearProgressIndicator(
                                progress = { progressState.overallProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = BrushedGold,
                                trackColor = Color.White.copy(alpha = 0.16f)
                            )

                            Button(
                                onClick = onEnterClassroom,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AcademicCrimson,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("start_modulo_0_button")
                            ) {
                                Icon(Icons.Filled.School, contentDescription = null)
                                Spacer(modifier = Modifier.size(8.dp))
                                Text("Entrar al Aula Virtual (Módulo 0)")
                                Spacer(modifier = Modifier.size(8.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                            }
                        }
                    }
                }

                // Panel del estudiante: accesos rápidos
                Text(
                    text = "Panel del estudiante",
                    style = MaterialTheme.typography.titleLarge,
                    color = ObsidianBlack
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StudentQuickCard(
                        icon = Icons.Filled.Route,
                        title = "Ruta 0–C2",
                        subtitle = "Módulo 0 + MCER",
                        badge = "7 etapas",
                        onClick = onOpenRoadmap,
                        testTag = "home_roadmap_card",
                        modifier = Modifier.weight(1f)
                    )
                    StudentQuickCard(
                        icon = Icons.Filled.Book,
                        title = "Cuaderno",
                        subtitle = "${progressState.notebookCount} apuntes",
                        badge = "Inteligente",
                        onClick = onOpenNotebook,
                        testTag = "home_notebook_card",
                        modifier = Modifier.weight(1f)
                    )
                }

                // Método pedagógico 5x5
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = AcademicCrimson
                            )
                            Text(
                                text = "Nuestro Método Pedagógico 5×5",
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack
                            )
                        }
                        Text(
                            text = "No memorizas listas sin sentido. Cada lección sigue cinco pasos progresivos:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        PedagogicalPhase.entries.forEach { phase ->
                            val done = phase in progressState.completedPhases
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (done) GoldContainer.copy(alpha = 0.65f) else ParchmentSurface.copy(alpha = 0.6f))
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "${phase.stepNumber}. ${phase.titleEs}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (done) OnGoldContainer else ObsidianBlack
                                )
                                Text(
                                    text = phase.subtitleEs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = onOpenProgress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("home_view_progress_button")
                        ) {
                            Icon(Icons.Filled.MenuBook, contentDescription = null)
                            Spacer(modifier = Modifier.size(8.dp))
                            Text("Ver evaluaciones y competencias")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudentQuickCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    badge: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag(testTag)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ParchmentSurface
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = ObsidianBlack,
                        modifier = Modifier.padding(8.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = GoldContainer
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = OnGoldContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = ObsidianBlack)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
