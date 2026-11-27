package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.audio.VoicePlaybackState
import com.example.data.curriculum.Modulo0Content
import com.example.domain.model.PedagogicalExercise
import com.example.domain.model.PedagogicalPhase
import com.example.domain.model.PronounEntry
import com.example.ui.ClassroomUiState
import com.example.ui.ExerciseFeedbackState
import com.example.ui.ProgressSummaryUiState
import com.example.ui.components.DigitalChalkboard
import com.example.ui.components.FiveByFiveStepper
import com.example.ui.components.GermanFlagAccentBar
import com.example.ui.components.PedagogicalExerciseCard
import com.example.ui.components.PronounGrammarTable
import com.example.ui.components.VirtualProfessorPanel
import com.example.ui.components.VirtualProfessorSheet
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.AcademyMonoFont
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.WarmBorder

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualClassroomScreen(
    classroomState: ClassroomUiState,
    voiceState: VoicePlaybackState,
    progressState: ProgressSummaryUiState,
    onPhaseSelected: (PedagogicalPhase) -> Unit,
    onCompletePhaseAndAdvance: () -> Unit,
    onPronounSelected: (PronounEntry) -> Unit,
    onSpeakGerman: (String) -> Unit,
    onSpeakSpanish: (String) -> Unit,
    onRepeatAudio: () -> Unit,
    onPauseAudio: () -> Unit,
    onSpeedSelected: (Float) -> Unit,
    onToggleTranslations: () -> Unit,
    onToggleSubtitles: () -> Unit,
    onToggleDiscovery: (String) -> Unit,
    onSubmitExercise: (PedagogicalExercise, Int) -> Unit,
    onSubmitAlternative: (PedagogicalExercise, Int) -> Unit,
    onSaveToNotebook: (String, String, String, String, String, String) -> Unit,
    onSetTutorOpen: (Boolean) -> Unit,
    onAskProfessor: (String) -> Unit,
    onShowOnChalkboard: (String, String, String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var savedBannerText by remember { mutableStateOf<String?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 92.dp),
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
                        text = Modulo0Content.UNIT_TITLE,
                        style = MaterialTheme.typography.headlineSmall,
                        color = ObsidianBlack
                    )
                    FiveByFiveStepper(
                        currentPhase = classroomState.currentPhase,
                        completedPhases = progressState.completedPhases,
                        onPhaseSelected = onPhaseSelected
                    )
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    VirtualProfessorPanel(
                        voiceState = voiceState,
                        showTranslations = classroomState.showTranslations,
                        showSubtitles = classroomState.showSubtitles,
                        subtitleText = classroomState.subtitleText,
                        onRepeatClick = onRepeatAudio,
                        onPauseClick = onPauseAudio,
                        onSpeedSelected = onSpeedSelected,
                        onToggleTranslations = onToggleTranslations,
                        onToggleSubtitles = onToggleSubtitles,
                        onSpeakSubtitle = { onSpeakSpanish(classroomState.subtitleText) }
                    )

                    DigitalChalkboard(
                        titleEs = classroomState.chalkboardTitleEs,
                        germanText = classroomState.chalkboardGerman,
                        phoneticText = classroomState.chalkboardPhonetic,
                        spanishText = classroomState.chalkboardSpanish,
                        showTranslation = classroomState.showTranslations,
                        onSpeakGerman = { onSpeakGerman(classroomState.chalkboardGerman) }
                    )
                }
            }

            savedBannerText?.let { notice ->
                item {
                    Surface(
                        color = GoldContainer,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, BrushedGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = notice,
                            style = MaterialTheme.typography.labelLarge,
                            color = OnGoldContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            when (classroomState.currentPhase) {
                PedagogicalPhase.VER -> {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Objetivos y conocimientos previos
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, WarmBorder)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Objetivos de esta lección",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = AcademicCrimson
                                    )
                                    Modulo0Content.learningObjectives.forEach { obj ->
                                        Text(
                                            text = "• $obj",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = ObsidianBlack
                                        )
                                    }
                                    Surface(
                                        color = ParchmentSurface,
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = Modulo0Content.prerequisiteConceptTitle,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = ObsidianBlack
                                            )
                                            Text(
                                                text = Modulo0Content.prerequisiteConceptBody,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = ObsidianBlack
                                            )
                                        }
                                    }
                                    Text(
                                        text = "Idea visual: ${Modulo0Content.fiveYearOldMetaphor}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            // Selector interactivo de los 9 pronombres
                            Text(
                                text = "Toca cada pronombre para proyectarlo en el pizarrón y escucharlo:",
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Modulo0Content.pronouns.forEach { entry ->
                                    val selected = entry.id == classroomState.selectedPronoun.id
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (selected) ObsidianBlack else MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(
                                            1.5.dp,
                                            if (selected) BrushedGold else WarmBorder
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("pronoun_chip_${entry.id}")
                                            .clickable { onPronounSelected(entry) }
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = entry.german,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                color = if (selected) BrushedGold else ObsidianBlack
                                            )
                                            if (classroomState.showTranslations) {
                                                Text(
                                                    text = entry.spanish,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Ficha ampliada del pronombre activo
                            val active = classroomState.selectedPronoun
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, WarmBorder)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${active.german} = ${if (classroomState.showTranslations) active.spanish else "•••"}",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = ObsidianBlack
                                        )
                                        OutlinedButton(
                                            onClick = {
                                                onSaveToNotebook(
                                                    "Pronombre «${active.german}»",
                                                    active.exampleDe,
                                                    "${active.spanish} — ${active.exampleEs}",
                                                    "${active.ipa} · ${active.phoneticEs}",
                                                    active.simpleExplanation,
                                                    "Pronombre"
                                                )
                                                savedBannerText = "Guardado «${active.german}» en tu Cuaderno Inteligente."
                                            }
                                        ) {
                                            Icon(Icons.Filled.BookmarkAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(modifier = Modifier.size(6.dp))
                                            Text("Guardar")
                                        }
                                    }
                                    Text(
                                        text = "Cómo suena: ${active.phoneticEs} (${active.ipa})",
                                        fontFamily = AcademyMonoFont,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = AcademicCrimson
                                    )
                                    Text(
                                        text = active.simpleExplanation,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = ObsidianBlack
                                    )
                                    Text(
                                        text = "Nota cultural: ${active.culturalTip}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                PedagogicalPhase.ENTENDER -> {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PronounGrammarTable(
                                showTranslations = classroomState.showTranslations,
                                onPronounSpeak = { phrase -> onSpeakGerman(phrase) }
                            )

                            Card(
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
                                        Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = AcademicCrimson)
                                        Text(
                                            text = "Cultura, cortesía y registro (du vs. Sie)",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = ObsidianBlack
                                        )
                                    }
                                    Modulo0Content.culturePoints.forEach { point ->
                                        Surface(
                                            color = ParchmentSurface,
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable {
                                                    onShowOnChalkboard(
                                                        "Cortesía · ${point.recommendedPronoun}",
                                                        point.germanPhrase,
                                                        "Pronombre recomendado: ${point.recommendedPronoun}",
                                                        point.spanishTranslation,
                                                        point.riskWarningEs
                                                    )
                                                }
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = "${point.situationEs} → Usa «${point.recommendedPronoun}»",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = ObsidianBlack
                                                )
                                                Text(
                                                    text = point.germanPhrase,
                                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                                    color = AcademicCrimson
                                                )
                                                if (classroomState.showTranslations) {
                                                    Text(
                                                        text = point.spanishTranslation,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                                Text(
                                                    text = "Riesgo social: ${point.riskWarningEs}",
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

                PedagogicalPhase.DESCUBRIR -> {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Descubre cómo funciona la mente del idioma alemán",
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack
                            )
                            Modulo0Content.discoveryCards.forEach { card ->
                                val expanded = card.id in classroomState.expandedDiscoveryIds
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, WarmBorder),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onToggleDiscovery(card.id) }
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
                                            Text(
                                                text = card.questionEs,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = ObsidianBlack,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Icon(
                                                imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                                contentDescription = null
                                            )
                                        }
                                        AnimatedVisibility(visible = expanded) {
                                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Text(
                                                    text = "Explicación sencilla: ${card.simpleAnalogyEs}",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = ObsidianBlack
                                                )
                                                Text(
                                                    text = "Regla académica: ${card.academicRuleEs}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Surface(
                                                    color = ParchmentSurface,
                                                    shape = RoundedCornerShape(10.dp),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .clickable { onSpeakGerman(card.exampleDe) }
                                                ) {
                                                    Column(modifier = Modifier.padding(10.dp)) {
                                                        Text(
                                                            text = card.exampleDe,
                                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                                            color = AcademicCrimson
                                                        )
                                                        if (classroomState.showTranslations) {
                                                            Text(
                                                                text = card.exampleEs,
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

                            Text(
                                text = "Vocabulario alemán-español de apoyo",
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }

                    items(Modulo0Content.essentialVocabulary, key = { it.id }) { vocab ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 680.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, WarmBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${vocab.german}  [${vocab.phoneticEs}]",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = ObsidianBlack
                                    )
                                    if (classroomState.showTranslations) {
                                        Text(
                                            text = vocab.spanish,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = AcademicCrimson
                                        )
                                        Text(
                                            text = "${vocab.exampleDe} → ${vocab.exampleEs}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } else {
                                        Text(
                                            text = vocab.exampleDe,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = ParchmentSurface,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clickable { onSpeakGerman("${vocab.german}. ${vocab.exampleDe}") }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Escuchar ${vocab.german}",
                                        tint = ObsidianBlack,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = GoldContainer,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clickable {
                                            onSaveToNotebook(
                                                vocab.german,
                                                vocab.exampleDe,
                                                "${vocab.spanish} — ${vocab.exampleEs}",
                                                vocab.phoneticEs,
                                                "Categoría: ${vocab.category}",
                                                "Vocabulario"
                                            )
                                            savedBannerText = "Guardado «${vocab.german}» en tu Cuaderno."
                                        }
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.BookmarkAdd,
                                        contentDescription = "Guardar en cuaderno",
                                        tint = OnGoldContainer,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                PedagogicalPhase.PRACTICAR, PedagogicalPhase.DEMOSTRAR -> {
                    val phaseExercises = Modulo0Content.practiceExercises.filter {
                        it.phase == classroomState.currentPhase
                    }
                    items(phaseExercises, key = { it.id }) { exercise ->
                        PedagogicalExerciseCard(
                            exercise = exercise,
                            feedbackState = classroomState.exerciseStates[exercise.id]
                                ?: ExerciseFeedbackState.Unanswered,
                            showTranslations = classroomState.showTranslations,
                            onSelectOption = { idx -> onSubmitExercise(exercise, idx) },
                            onSelectAlternativeOption = { idx -> onSubmitAlternative(exercise, idx) },
                            onSpeakGerman = onSpeakGerman,
                            modifier = Modifier.widthIn(max = 680.dp)
                        )
                    }
                }
            }

            // Botón de avance pedagógico
            item {
                val isLastPhase = classroomState.currentPhase == PedagogicalPhase.DEMOSTRAR
                Button(
                    onClick = onCompletePhaseAndAdvance,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isLastPhase) ObsidianBlack else AcademicCrimson,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .minimumInteractiveComponentSize()
                        .testTag("complete_phase_button")
                ) {
                    Text(
                        text = if (isLastPhase) {
                            "Registrar Unidad 0.1 como completada"
                        } else {
                            "Marcar fase ${classroomState.currentPhase.titleEs} y avanzar"
                        }
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }

        // Botón flotante para abrir al Profesor Virtual (Gemini IA)
        FloatingActionButton(
            onClick = { onSetTutorOpen(true) },
            containerColor = ObsidianBlack,
            contentColor = BrushedGold,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .testTag("ask_professor_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Filled.Psychology, contentDescription = "Preguntar al Prof. Lukas")
                Text(
                    text = "Preguntar al Prof. IA",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        if (classroomState.tutorOpen) {
            VirtualProfessorSheet(
                messages = classroomState.tutorMessages,
                isResponding = classroomState.isTutorResponding,
                onDismiss = { onSetTutorOpen(false) },
                onSendQuestion = onAskProfessor,
                onSpeakSpanish = onSpeakSpanish
            )
        }
    }
}
