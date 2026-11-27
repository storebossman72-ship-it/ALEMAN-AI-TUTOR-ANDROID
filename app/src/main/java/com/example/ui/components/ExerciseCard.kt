package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lightbulb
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
import com.example.domain.model.PedagogicalExercise
import com.example.ui.ExerciseFeedbackState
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

@Composable
fun PedagogicalExerciseCard(
    exercise: PedagogicalExercise,
    feedbackState: ExerciseFeedbackState,
    showTranslations: Boolean,
    onSelectOption: (Int) -> Unit,
    onSelectAlternativeOption: (Int) -> Unit,
    onSpeakGerman: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, WarmBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                Surface(
                    shape = RoundedCornerShape(50),
                    color = GoldContainer
                ) {
                    Text(
                        text = "Competencia: ${exercise.competency.labelEs}",
                        style = MaterialTheme.typography.labelSmall,
                        color = OnGoldContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                exercise.audioCueDe?.let { cue ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = ObsidianBlack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clickable { onSpeakGerman(cue) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Escuchar audio del ejercicio",
                                tint = BrushedGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Escuchar",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Text(
                text = exercise.instructionEs,
                style = MaterialTheme.typography.titleMedium,
                color = ObsidianBlack
            )
            Text(
                text = exercise.contextEs,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                color = ParchmentSurface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = exercise.promptDe,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = ObsidianBlack
                    )
                    if (showTranslations) {
                        Text(
                            text = exercise.promptEs,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Opciones principales
            exercise.options.forEachIndexed { index, option ->
                val isSelectedCorrect = feedbackState is ExerciseFeedbackState.Correct && index == exercise.correctIndex
                val isChosenWrong = feedbackState is ExerciseFeedbackState.NeedsAlternativePractice && index == feedbackState.chosenIndex
                val isRevealedCorrect = feedbackState is ExerciseFeedbackState.NeedsAlternativePractice && index == exercise.correctIndex

                val bg = when {
                    isSelectedCorrect || isRevealedCorrect -> SuccessSoft
                    isChosenWrong -> CrimsonSoft
                    else -> Color.White
                }
                val border = when {
                    isSelectedCorrect || isRevealedCorrect -> SuccessEmerald
                    isChosenWrong -> AcademicCrimson
                    else -> WarmBorder
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = bg,
                    border = BorderStroke(1.2.dp, border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("exercise_${exercise.id}_opt_$index")
                        .clickable(enabled = feedbackState is ExerciseFeedbackState.Unanswered) {
                            onSelectOption(index)
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = ObsidianBlack,
                            modifier = Modifier.weight(1f)
                        )
                        if (isSelectedCorrect || isRevealedCorrect) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Respuesta correcta",
                                tint = SuccessEmerald
                            )
                        } else if (isChosenWrong) {
                            Icon(
                                imageVector = Icons.Filled.ErrorOutline,
                                contentDescription = "Respuesta incorrecta",
                                tint = AcademicCrimson
                            )
                        }
                    }
                }
            }

            // Retroalimentación detallada
            when (feedbackState) {
                ExerciseFeedbackState.Unanswered -> Unit

                is ExerciseFeedbackState.Correct -> {
                    Surface(
                        color = SuccessSoft,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, SuccessEmerald)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessEmerald)
                            Text(
                                text = feedbackState.explanationEs,
                                style = MaterialTheme.typography.bodyMedium,
                                color = ObsidianBlack
                            )
                        }
                    }
                }

                is ExerciseFeedbackState.NeedsAlternativePractice -> {
                    // Diagnóstico pedagógico completo + práctica diferente
                    Surface(
                        color = CrimsonSoft.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, AcademicCrimson)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Respuesta correcta: «${feedbackState.correctAnswerText}»",
                                style = MaterialTheme.typography.titleSmall,
                                color = AcademicCrimson
                            )
                            Text(
                                text = "Por qué ocurrió el error: ${feedbackState.errorExplanationEs}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = ObsidianBlack
                            )
                            Surface(
                                color = Color.White,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSpeakGerman(feedbackState.exampleDe) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Escuchar ejemplo",
                                        tint = ObsidianBlack,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Column {
                                        Text(
                                            text = "Ejemplo: ${feedbackState.exampleDe}",
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = ObsidianBlack
                                        )
                                        Text(
                                            text = "Traducción: ${feedbackState.exampleEs}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Práctica diferente (sin obligar a repetir el mismo ejercicio mecánicamente)
                    Surface(
                        color = GoldContainer.copy(alpha = 0.75f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, BrushedGold)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = OnGoldContainer)
                                Text(
                                    text = exercise.alternativeInstructionEs,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = OnGoldContainer
                                )
                            }
                            Text(
                                text = exercise.alternativePromptDe,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = ObsidianBlack
                            )
                            exercise.alternativeOptions.forEachIndexed { altIdx, altOption ->
                                val isAltChosen = feedbackState.alternativeAnsweredIndex == altIdx
                                val isAltRight = altIdx == exercise.alternativeCorrectIndex
                                val altBg = when {
                                    feedbackState.alternativeAnsweredIndex != null && isAltRight -> SuccessSoft
                                    isAltChosen && !isAltRight -> CrimsonSoft
                                    else -> Color.White
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(altBg)
                                        .clickable { onSelectAlternativeOption(altIdx) }
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = altOption,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = ObsidianBlack
                                    )
                                }
                            }
                            if (feedbackState.alternativeAnsweredIndex != null) {
                                Text(
                                    text = exercise.alternativeFeedbackEs,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ObsidianBlack
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
