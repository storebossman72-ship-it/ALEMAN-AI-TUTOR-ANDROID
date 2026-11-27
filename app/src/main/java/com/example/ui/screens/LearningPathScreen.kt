package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.LockClock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.Modulo0Content
import com.example.domain.model.LevelStatus
import com.example.ui.ProgressSummaryUiState
import com.example.ui.components.GermanFlagAccentBar
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.SuccessSoft
import com.example.ui.theme.WarmBorder

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LearningPathScreen(
    progressState: ProgressSummaryUiState,
    onOpenModulo0: () -> Unit,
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
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GermanFlagAccentBar()
                Text(
                    text = "Ruta de Aprendizaje MCER",
                    style = MaterialTheme.typography.headlineMedium,
                    color = ObsidianBlack,
                    modifier = Modifier.padding(top = 6.dp)
                )
                Text(
                    text = "Currículo progresivo desde cero absoluto (Módulo 0) hasta maestría académica (C2). En esta primera entrega está habilitado el Módulo 0 completo.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(Modulo0Content.cefrRoadmap, key = { it.code }) { level ->
            val isActive = level.status == LevelStatus.ACTIVE
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isActive) MaterialTheme.colorScheme.surface else ParchmentSurface.copy(alpha = 0.55f)
                ),
                border = BorderStroke(
                    width = if (isActive) 1.5.dp else 1.dp,
                    color = if (isActive) ObsidianBlack else WarmBorder
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isActive) 3.dp else 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isActive) ObsidianBlack else WarmBorder)
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = level.code,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isActive) BrushedGold else ObsidianBlack,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column {
                                Text(
                                    text = level.titleEs,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ObsidianBlack
                                )
                                Text(
                                    text = level.subtitleEs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isActive) SuccessSoft else GoldContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (!isActive) {
                                    Icon(
                                        imageVector = Icons.Filled.LockClock,
                                        contentDescription = null,
                                        tint = OnGoldContainer,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = if (isActive) "Disponible" else "Próxima etapa",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isActive) SuccessEmerald else OnGoldContainer
                                )
                            }
                        }
                    }

                    Text(
                        text = level.descriptionEs,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        level.keyTopics.forEach { topic ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isActive) CrimsonSoft.copy(alpha = 0.65f) else Color.White.copy(alpha = 0.7f),
                                border = BorderStroke(1.dp, WarmBorder)
                            ) {
                                Text(
                                    text = topic,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isActive) AcademicCrimson else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    if (isActive) {
                        val completedCount = progressState.completedPhases.size
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Fases 5×5 completadas: $completedCount / 5",
                                style = MaterialTheme.typography.labelMedium,
                                color = ObsidianBlack
                            )
                            Button(
                                onClick = onOpenModulo0,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = AcademicCrimson,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("roadmap_enter_modulo_0")
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.size(4.dp))
                                Text("Abrir lección")
                                Spacer(modifier = Modifier.size(4.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                            }
                        }
                    } else {
                        Text(
                            text = "Contenido planificado (${level.totalUnits} unidades) — se desbloqueará tras completar las etapas previas.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
