package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.SubtitlesOff
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.audio.VoicePlaybackState
import com.example.data.curriculum.Modulo0Content
import com.example.domain.model.PedagogicalPhase
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.AcademyMonoFont
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.ChalkCrimson
import com.example.ui.theme.ChalkGold
import com.example.ui.theme.ChalkMuted
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ChalkboardFrame
import com.example.ui.theme.ChalkboardSlate
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.SuccessEmerald
import com.example.ui.theme.WarmBorder

@Composable
fun GermanFlagAccentBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(4.dp)
            .clip(RoundedCornerShape(50))
    ) {
        Box(modifier = Modifier.weight(1f).height(4.dp).background(ObsidianBlack))
        Box(modifier = Modifier.weight(1f).height(4.dp).background(AcademicCrimson))
        Box(modifier = Modifier.weight(1f).height(4.dp).background(BrushedGold))
    }
}

@Composable
fun FiveByFiveStepper(
    currentPhase: PedagogicalPhase,
    completedPhases: Set<PedagogicalPhase>,
    onPhaseSelected: (PedagogicalPhase) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PedagogicalPhase.entries.forEach { phase ->
            val isSelected = phase == currentPhase
            val isCompleted = phase in completedPhases
            val containerColor = when {
                isSelected -> ObsidianBlack
                isCompleted -> GoldContainer
                else -> MaterialTheme.colorScheme.surface
            }
            val contentColor = when {
                isSelected -> Color.White
                isCompleted -> OnGoldContainer
                else -> ObsidianBlack
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = containerColor,
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) BrushedGold else WarmBorder
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("phase_step_${phase.name.lowercase()}")
                    .clickable { onPhaseSelected(phase) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (isCompleted && !isSelected) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Fase completada",
                            tint = SuccessEmerald,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) AcademicCrimson else ParchmentSurface
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = phase.stepNumber.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) Color.White else ObsidianBlack
                            )
                        }
                    }
                    Text(
                        text = phase.titleEs,
                        style = MaterialTheme.typography.labelLarge,
                        color = contentColor,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun VirtualProfessorPanel(
    voiceState: VoicePlaybackState,
    showTranslations: Boolean,
    showSubtitles: Boolean,
    subtitleText: String,
    onRepeatClick: () -> Unit,
    onPauseClick: () -> Unit,
    onSpeedSelected: (Float) -> Unit,
    onToggleTranslations: () -> Unit,
    onToggleSubtitles: () -> Unit,
    onSpeakSubtitle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, WarmBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_prof_avatar),
                    contentDescription = "Profesor virtual Lukas Weber",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .border(2.dp, BrushedGold, CircleShape)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Prof. Lukas Weber",
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianBlack
                        )
                        Surface(
                            color = if (voiceState.isSpeaking) CrimsonSoft else GoldContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (voiceState.isSpeaking) "Hablando (${voiceState.currentLanguageLabel})" else "Voz lista",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (voiceState.isSpeaking) AcademicCrimson else OnGoldContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = "Tutor académico · Audio paso a paso",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onToggleSubtitles,
                    modifier = Modifier.testTag("toggle_subtitles_button")
                ) {
                    Icon(
                        imageVector = if (showSubtitles) Icons.Filled.Subtitles else Icons.Filled.SubtitlesOff,
                        contentDescription = if (showSubtitles) "Ocultar subtítulos" else "Mostrar subtítulos",
                        tint = if (showSubtitles) AcademicCrimson else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AnimatedVisibility(visible = showSubtitles) {
                Surface(
                    color = ParchmentSurface,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSpeakSubtitle() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Escuchar explicación en español",
                            tint = ObsidianBlack,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = subtitleText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = ObsidianBlack,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Controles de audio y traducciones
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ControlPillButton(
                    icon = Icons.Filled.Replay,
                    label = "Repetir",
                    onClick = onRepeatClick,
                    highlighted = false,
                    testTag = "audio_repeat_button"
                )
                ControlPillButton(
                    icon = Icons.Filled.Pause,
                    label = "Pausar",
                    onClick = onPauseClick,
                    highlighted = voiceState.isSpeaking,
                    testTag = "audio_pause_button"
                )

                val speeds = listOf(0.6f to "0.6x Lento", 0.8f to "0.8x", 1.0f to "1.0x")
                speeds.forEach { (rate, label) ->
                    val selected = kotlin.math.abs(voiceState.speechRate - rate) < 0.08f
                    FilterChip(
                        selected = selected,
                        onClick = { onSpeedSelected(rate) },
                        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ObsidianBlack,
                            selectedLabelColor = BrushedGold
                        ),
                        modifier = Modifier.testTag("speed_${label.replace(" ", "_")}")
                    )
                }

                FilterChip(
                    selected = showTranslations,
                    onClick = onToggleTranslations,
                    leadingIcon = {
                        Icon(
                            imageVector = if (showTranslations) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (showTranslations) "Ocultar traducción" else "Mostrar traducción",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = GoldContainer,
                        selectedLabelColor = OnGoldContainer
                    ),
                    modifier = Modifier.testTag("toggle_translations_button")
                )
            }

            voiceState.statusNotice?.let { notice ->
                Text(
                    text = notice,
                    style = MaterialTheme.typography.bodySmall,
                    color = AcademicCrimson
                )
            }
        }
    }
}

@Composable
private fun ControlPillButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    highlighted: Boolean,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (highlighted) CrimsonSoft else ParchmentSurface,
        border = BorderStroke(1.dp, if (highlighted) AcademicCrimson else WarmBorder),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag(testTag)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (highlighted) AcademicCrimson else ObsidianBlack,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (highlighted) AcademicCrimson else ObsidianBlack
            )
        }
    }
}

@Composable
fun DigitalChalkboard(
    titleEs: String,
    germanText: String,
    phoneticText: String,
    spanishText: String,
    showTranslation: Boolean,
    onSpeakGerman: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("digital_chalkboard"),
        shape = RoundedCornerShape(20.dp),
        color = ChalkboardSlate,
        border = BorderStroke(3.dp, ChalkboardFrame),
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(ChalkboardSlate, Color(0xFF131B18))
                    )
                )
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(ChalkGold)
                        )
                        Text(
                            text = "PIZARRÓN DIGITAL · ${titleEs.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChalkGold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = ChalkboardFrame,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("chalkboard_speak_button")
                            .clickable { onSpeakGerman() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Escuchar pizarrón en alemán",
                                tint = ChalkGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Oír DE",
                                style = MaterialTheme.typography.labelSmall,
                                color = ChalkWhite
                            )
                        }
                    }
                }

                Text(
                    text = germanText,
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChalkWhite
                )

                Text(
                    text = "Pronunciación orientativa: $phoneticText",
                    fontFamily = AcademyMonoFont,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChalkGold
                )

                AnimatedVisibility(visible = showTranslation) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        HorizontalDivider(color = ChalkboardFrame)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Translate,
                                contentDescription = null,
                                tint = ChalkCrimson,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = spanishText,
                                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                                color = ChalkWhite
                            )
                        }
                    }
                }

                if (!showTranslation) {
                    Text(
                        text = "Traducción oculta para entrenar tu memoria activa (puedes mostrarla arriba).",
                        style = MaterialTheme.typography.bodySmall,
                        color = ChalkMuted
                    )
                }
            }
        }
    }
}

@Composable
fun PronounGrammarTable(
    showTranslations: Boolean,
    onPronounSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, WarmBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Tabla de referencia · Pronombres personales",
                style = MaterialTheme.typography.titleMedium,
                color = ObsidianBlack
            )
            Text(
                text = "Toca cualquier fila para escuchar la pronunciación alemana.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ObsidianBlack, RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            ) {
                Text("Alemán", style = MaterialTheme.typography.labelMedium, color = BrushedGold, modifier = Modifier.weight(0.9f))
                Text("Sonido", style = MaterialTheme.typography.labelMedium, color = Color.White, modifier = Modifier.weight(1.1f))
                Text("Español / Uso", style = MaterialTheme.typography.labelMedium, color = Color.White, modifier = Modifier.weight(1.5f))
            }

            Modulo0Content.pronouns.forEachIndexed { index, p ->
                val bg = if (index % 2 == 0) ParchmentSurface.copy(alpha = 0.55f) else Color.Transparent
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(bg)
                        .clickable { onPronounSpeak("${p.german}. ${p.exampleDe}") }
                        .padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(0.9f)) {
                        Text(
                            text = p.german,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (p.id == "Sie_formal") AcademicCrimson else ObsidianBlack
                        )
                        Text(
                            text = p.numberLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = p.phoneticEs,
                        fontFamily = AcademyMonoFont,
                        style = MaterialTheme.typography.bodySmall,
                        color = ObsidianBlack,
                        modifier = Modifier.weight(1.1f)
                    )
                    Column(modifier = Modifier.weight(1.5f)) {
                        Text(
                            text = if (showTranslations) p.spanish else "••• (oculto)",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = ObsidianBlack
                        )
                        Text(
                            text = "${p.personLabel} · ${p.registerBadge}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
