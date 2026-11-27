package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.Modulo0Content
import com.example.domain.model.Competency
import com.example.domain.model.PedagogicalPhase
import com.example.ui.ProgressSummaryUiState
import com.example.ui.components.GermanFlagAccentBar
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.SuccessSoft
import com.example.ui.theme.WarmBorder

@Composable
fun StudentProgressScreen(
    progressState: ProgressSummaryUiState,
    onGoToClassroom: () -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GermanFlagAccentBar()
                Text(
                    text = "Evaluaciones y Progreso",
                    style = MaterialTheme.typography.headlineMedium,
                    color = ObsidianBlack,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = "Seguimiento local real de tu avance en el Módulo 0 y las seis competencias lingüísticas.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Resumen global
                Card(
                    colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Módulo 0 · Unidad 0.1",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BrushedGold
                                )
                                Text(
                                    text = "Dominio actual: ${(progressState.overallProgress * 100).toInt()}%",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.White
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = AcademicCrimson
                            ) {
                                Text(
                                    text = "${progressState.completedPhases.size}/5 fases",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progressState.overallProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = BrushedGold,
                            trackColor = Color.White.copy(alpha = 0.16f)
                        )

                        val masteredEx = progressState.exerciseResults.values.count { it.mastered }
                        Text(
                            text = "Ejercicios demostrados con comprensión: $masteredEx / ${Modulo0Content.practiceExercises.size} · Apuntes en cuaderno: ${progressState.notebookCount}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                // Competencias (6)
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Desglose por competencias",
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianBlack
                        )
                        Competency.entries.forEach { comp ->
                            val score = progressState.competencyMastery[comp] ?: 0f
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = comp.labelEs,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = ObsidianBlack
                                    )
                                    Text(
                                        text = "${(score * 100).toInt()}%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = AcademicCrimson
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { score },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = AcademicCrimson,
                                    trackColor = ParchmentSurface
                                )
                                Text(
                                    text = comp.descriptionEs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Checklist fases 5x5
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, WarmBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Registro del Método 5×5",
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianBlack
                        )
                        PedagogicalPhase.entries.forEach { phase ->
                            val done = phase in progressState.completedPhases
                            Surface(
                                color = if (done) SuccessSoft else ParchmentSurface.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${phase.stepNumber}. ${phase.titleEs}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = ObsidianBlack
                                        )
                                        Text(
                                            text = phase.subtitleEs,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (done) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Completada",
                                            tint = SuccessEmerald
                                        )
                                    } else {
                                        Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                                            Text(
                                                text = "Pendiente",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = OnGoldContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onGoToClassroom,
                        colors = ButtonDefaults.buttonColors(containerColor = AcademicCrimson),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("progress_open_classroom_button")
                    ) {
                        Icon(Icons.Filled.School, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Ir al Aula")
                    }
                    OutlinedButton(
                        onClick = onResetProgress,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("reset_demo_progress_button")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Reiniciar")
                    }
                }
            }
        }
    }
}
