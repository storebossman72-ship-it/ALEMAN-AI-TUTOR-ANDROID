package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.VirtualProfessorRepository
import com.example.data.audio.GermanVoiceTutor
import com.example.data.audio.VoicePlaybackState
import com.example.data.curriculum.Modulo0Content
import com.example.data.local.AcademyDatabase
import com.example.data.local.ExerciseResultEntity
import com.example.data.local.NotebookEntryEntity
import com.example.data.local.PhaseCompletionEntity
import com.example.domain.model.Competency
import com.example.domain.model.PedagogicalExercise
import com.example.domain.model.PedagogicalPhase
import com.example.domain.model.PronounEntry
import com.example.domain.model.TutorChatMessage
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "AcademyViewModel"

sealed interface ExerciseFeedbackState {
    data object Unanswered : ExerciseFeedbackState
    data class Correct(val explanationEs: String) : ExerciseFeedbackState
    data class NeedsAlternativePractice(
        val chosenIndex: Int,
        val correctAnswerText: String,
        val errorExplanationEs: String,
        val exampleDe: String,
        val exampleEs: String,
        val alternativeAnsweredIndex: Int? = null,
        val alternativeMastered: Boolean = false
    ) : ExerciseFeedbackState
}

data class ClassroomUiState(
    val currentPhase: PedagogicalPhase = PedagogicalPhase.VER,
    val selectedPronoun: PronounEntry = Modulo0Content.pronouns.first(),
    val chalkboardTitleEs: String = "Presentación en el pizarrón",
    val chalkboardGerman: String = "Ich lerne Deutsch.",
    val chalkboardPhonetic: String = "[ij lerne doich]",
    val chalkboardSpanish: String = "Yo aprendo alemán.",
    val showTranslations: Boolean = true,
    val showSubtitles: Boolean = true,
    val subtitleText: String = "Prof. Lukas: Bienvenido al Módulo 0. Empezamos observando cómo el alemán señala a cada persona.",
    val expandedDiscoveryIds: Set<String> = setOf("disc_three_sie"),
    val exerciseStates: Map<String, ExerciseFeedbackState> = emptyMap(),
    val tutorOpen: Boolean = false,
    val tutorMessages: List<TutorChatMessage> = listOf(
        TutorChatMessage(
            id = "welcome_prof",
            isFromProfessor = true,
            text = "Hallo! Soy el Prof. Lukas Weber. Estoy aquí para explicarte el alemán con claridad total y sin prisas. Puedes pedirme otra explicación, un ejemplo nuevo o preguntarme cualquier duda del Módulo 0."
        )
    ),
    val isTutorResponding: Boolean = false
)

data class ProgressSummaryUiState(
    val completedPhases: Set<PedagogicalPhase> = emptySet(),
    val exerciseResults: Map<String, ExerciseResultEntity> = emptyMap(),
    val notebookCount: Int = 0,
    val competencyMastery: Map<Competency, Float> = emptyMap(),
    val overallProgress: Float = 0f
)

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AcademyDatabase.getInstance(application)
    private val notebookDao = database.notebookDao()
    private val progressDao = database.progressDao()
    private val voiceTutor = GermanVoiceTutor(application)
    private val professorRepo = VirtualProfessorRepository()

    private val _classroomState = MutableStateFlow(ClassroomUiState())
    val classroomState: StateFlow<ClassroomUiState> = _classroomState.asStateFlow()

    val voiceState: StateFlow<VoicePlaybackState> = voiceTutor.state

    val notebookEntries: StateFlow<List<NotebookEntryEntity>> =
        notebookDao.observeAll().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val progressState: StateFlow<ProgressSummaryUiState> = combine(
        progressDao.observeCompletedPhases(),
        progressDao.observeExerciseResults(),
        notebookDao.observeAll()
    ) { phases, results, notes ->
        val completedPhaseSet = phases.mapNotNull { entity ->
            runCatching { PedagogicalPhase.valueOf(entity.phaseName) }.getOrNull()
        }.toSet()

        val resultsMap = results.associateBy { it.exerciseId }

        val competencyScores = Competency.entries.associateWith { comp ->
            val compExercises = Modulo0Content.practiceExercises.filter { it.competency == comp }
            if (compExercises.isEmpty()) {
                when (comp) {
                    Competency.HABLAR -> if (PedagogicalPhase.VER in completedPhaseSet) 0.55f else 0.15f
                    else -> if (completedPhaseSet.isNotEmpty()) 0.35f else 0.1f
                }
            } else {
                val masteredCount = compExercises.count { ex -> resultsMap[ex.id]?.mastered == true }
                (masteredCount.toFloat() / compExercises.size.toFloat()).coerceIn(0f, 1f)
            }
        }

        val totalSteps = PedagogicalPhase.entries.size + Modulo0Content.practiceExercises.size
        val completedSteps = completedPhaseSet.size + results.count { it.mastered }
        val overall = if (totalSteps > 0) (completedSteps.toFloat() / totalSteps.toFloat()).coerceIn(0f, 1f) else 0f

        ProgressSummaryUiState(
            completedPhases = completedPhaseSet,
            exerciseResults = resultsMap,
            notebookCount = notes.size,
            competencyMastery = competencyScores,
            overallProgress = overall
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProgressSummaryUiState()
    )

    private var tutorJob: Job? = null

    init {
        seedStarterNotebookIfEmpty()
    }

    private fun seedStarterNotebookIfEmpty() {
        viewModelScope.launch {
            if (notebookDao.count() == 0) {
                notebookDao.insert(
                    NotebookEntryEntity(
                        title = "Regla de oro: los 3 «sie / Sie»",
                        germanPhrase = "Sie (usted) · sie kommt (ella) · sie kommen (ellos)",
                        spanishMeaning = "La mayúscula distingue a «Usted»; el verbo (-t vs -en) distingue «ella» de «ellos».",
                        phoneticGuide = "[si]",
                        personalNote = "Nota inicial del Prof. Lukas: nunca olvides la S mayúscula en «Sie» formal.",
                        category = "Regla"
                    )
                )
                notebookDao.insert(
                    NotebookEntryEntity(
                        title = "Cultura: ¿du o Sie?",
                        germanPhrase = "Entschuldigung, können Sie mir helfen?",
                        spanishMeaning = "Disculpe, ¿puede usted ayudarme?",
                        phoneticGuide = "[entshúldigung, kenen si mia jelfen]",
                        personalNote = "Usar «Sie» con desconocidos adultos, policías, médicos o profesores muestra respeto.",
                        category = "Cultura"
                    )
                )
            }
        }
    }

    fun selectPhase(phase: PedagogicalPhase) {
        val subtitle = when (phase) {
            PedagogicalPhase.VER -> "Fase 1 (VER): Toca cada pronombre en el pizarrón y escucha su sonido real."
            PedagogicalPhase.ENTENDER -> "Fase 2 (ENTENDER): Analizamos la tabla completa y cuándo usar du frente a Sie."
            PedagogicalPhase.DESCUBRIR -> "Fase 3 (DESCUBRIR): Descubre los 3 secretos del alemán y guarda vocabulario clave."
            PedagogicalPhase.PRACTICAR -> "Fase 4 (PRACTICAR): Pon a prueba tu comprensión con diagnóstico inmediato."
            PedagogicalPhase.DEMOSTRAR -> "Fase 5 (DEMOSTRAR): Demuestra tu criterio cultural y lingüístico en situaciones reales."
        }
        _classroomState.value = _classroomState.value.copy(
            currentPhase = phase,
            subtitleText = subtitle
        )
    }

    fun markCurrentPhaseCompleted() {
        val current = _classroomState.value.currentPhase
        viewModelScope.launch {
            progressDao.markPhaseCompleted(PhaseCompletionEntity(current.name))
        }
        val nextIndex = (current.ordinal + 1).coerceAtMost(PedagogicalPhase.entries.lastIndex)
        selectPhase(PedagogicalPhase.entries[nextIndex])
    }

    fun selectPronoun(entry: PronounEntry) {
        _classroomState.value = _classroomState.value.copy(
            selectedPronoun = entry,
            chalkboardTitleEs = "${entry.personLabel} · ${entry.numberLabel} (${entry.registerBadge})",
            chalkboardGerman = "${entry.german} — ${entry.exampleDe}",
            chalkboardPhonetic = "${entry.ipa} · «${entry.phoneticEs}»",
            chalkboardSpanish = "${entry.spanish} — ${entry.exampleEs}",
            subtitleText = "Prof. Lukas: «${entry.german}» significa «${entry.spanish}». ${entry.simpleExplanation}"
        )
        voiceTutor.speakGerman("${entry.german}. ${entry.exampleDe}")
    }

    fun showOnChalkboardAndSpeak(
        titleEs: String,
        german: String,
        phonetic: String,
        spanish: String,
        subtitleEs: String
    ) {
        _classroomState.value = _classroomState.value.copy(
            chalkboardTitleEs = titleEs,
            chalkboardGerman = german,
            chalkboardPhonetic = phonetic,
            chalkboardSpanish = spanish,
            subtitleText = subtitleEs
        )
        voiceTutor.speakGerman(german)
    }

    fun speakGerman(text: String) {
        voiceTutor.speakGerman(text)
    }

    fun speakSpanish(text: String) {
        voiceTutor.speakSpanish(text)
    }

    fun repeatAudio() {
        voiceTutor.repeatLast()
    }

    fun pauseOrStopAudio() {
        voiceTutor.pauseOrStop()
    }

    fun setSpeechRate(rate: Float) {
        voiceTutor.setSpeechRate(rate)
    }

    fun toggleTranslations() {
        _classroomState.value = _classroomState.value.copy(
            showTranslations = !_classroomState.value.showTranslations
        )
    }

    fun toggleSubtitles() {
        _classroomState.value = _classroomState.value.copy(
            showSubtitles = !_classroomState.value.showSubtitles
        )
    }

    fun toggleDiscoveryCard(id: String) {
        val current = _classroomState.value.expandedDiscoveryIds
        val updated = if (id in current) current - id else current + id
        _classroomState.value = _classroomState.value.copy(expandedDiscoveryIds = updated)
    }

    fun submitExerciseAnswer(exercise: PedagogicalExercise, selectedIndex: Int) {
        val currentMap = _classroomState.value.exerciseStates.toMutableMap()
        if (selectedIndex == exercise.correctIndex) {
            currentMap[exercise.id] = ExerciseFeedbackState.Correct(exercise.successExplanationEs)
            _classroomState.value = _classroomState.value.copy(
                exerciseStates = currentMap,
                subtitleText = "Prof. Lukas: ¡Excelente! ${exercise.successExplanationEs}"
            )
            viewModelScope.launch {
                progressDao.upsertExerciseResult(
                    ExerciseResultEntity(
                        exerciseId = exercise.id,
                        competencyName = exercise.competency.name,
                        mastered = true,
                        neededAlternative = false
                    )
                )
            }
        } else {
            val correctText = exercise.options.getOrElse(exercise.correctIndex) { "" }
            currentMap[exercise.id] = ExerciseFeedbackState.NeedsAlternativePractice(
                chosenIndex = selectedIndex,
                correctAnswerText = correctText,
                errorExplanationEs = exercise.errorExplanationEs,
                exampleDe = exercise.translatedExampleDe,
                exampleEs = exercise.translatedExampleEs
            )
            _classroomState.value = _classroomState.value.copy(
                exerciseStates = currentMap,
                subtitleText = "Prof. Lukas: No pasa nada, revisemos por qué ocurrió el error y probemos con otro enfoque."
            )
            viewModelScope.launch {
                progressDao.upsertExerciseResult(
                    ExerciseResultEntity(
                        exerciseId = exercise.id,
                        competencyName = exercise.competency.name,
                        mastered = false,
                        neededAlternative = true
                    )
                )
            }
        }
    }

    fun submitAlternativePractice(exercise: PedagogicalExercise, selectedIndex: Int) {
        val currentMap = _classroomState.value.exerciseStates.toMutableMap()
        val existing = currentMap[exercise.id] as? ExerciseFeedbackState.NeedsAlternativePractice ?: return
        val isCorrect = selectedIndex == exercise.alternativeCorrectIndex
        currentMap[exercise.id] = existing.copy(
            alternativeAnsweredIndex = selectedIndex,
            alternativeMastered = isCorrect
        )
        _classroomState.value = _classroomState.value.copy(
            exerciseStates = currentMap,
            subtitleText = if (isCorrect) {
                "Prof. Lukas: ¡Comprobado! ${exercise.alternativeFeedbackEs}"
            } else {
                "Prof. Lukas: Observa la pista: ${exercise.alternativeFeedbackEs}"
            }
        )
        if (isCorrect) {
            viewModelScope.launch {
                progressDao.upsertExerciseResult(
                    ExerciseResultEntity(
                        exerciseId = exercise.id,
                        competencyName = exercise.competency.name,
                        mastered = true,
                        neededAlternative = true
                    )
                )
            }
        }
    }

    fun setTutorOpen(open: Boolean) {
        _classroomState.value = _classroomState.value.copy(tutorOpen = open)
    }

    fun askVirtualProfessor(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || _classroomState.value.isTutorResponding) return

        val studentMsg = TutorChatMessage(
            id = UUID.randomUUID().toString(),
            isFromProfessor = false,
            text = trimmed
        )
        val profMsgId = UUID.randomUUID().toString()
        val placeholderProfMsg = TutorChatMessage(
            id = profMsgId,
            isFromProfessor = true,
            text = "Pensando...",
            isStreaming = true
        )

        val historySnapshot = _classroomState.value.tutorMessages
            .filter { !it.isError && !it.isStreaming }
            .map { it.isFromProfessor to it.text }

        _classroomState.value = _classroomState.value.copy(
            tutorMessages = _classroomState.value.tutorMessages + studentMsg + placeholderProfMsg,
            isTutorResponding = true
        )

        val currentPhase = _classroomState.value.currentPhase
        val currentPronoun = _classroomState.value.selectedPronoun
        val contextSummary =
            "Fase ${currentPhase.titleEs} (${currentPhase.subtitleEs}). Pronombre en pizarrón: ${currentPronoun.german} (${currentPronoun.spanish})."

        tutorJob?.cancel()
        tutorJob = viewModelScope.launch {
            try {
                var finalResponse = ""
                professorRepo.askProfessorStream(
                    studentQuestion = trimmed,
                    lessonContext = contextSummary,
                    historyPairs = historySnapshot
                ).collect { partial ->
                    finalResponse = partial
                    updateProfMessage(profMsgId, partial, isStreaming = true, isError = false)
                }
                updateProfMessage(profMsgId, finalResponse, isStreaming = false, isError = false)
                _classroomState.value = _classroomState.value.copy(
                    isTutorResponding = false,
                    subtitleText = "Prof. Lukas respondió tu consulta en el chat del aula."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Error calling VirtualProfessorRepository", e)
                val errorText =
                    "No pude conectar con el servicio de Gemini (${e.localizedMessage ?: "error de red o App Check"}). " +
                        "Mientras tanto, puedes revisar la tabla gramatical y escuchar los ejemplos en el pizarrón."
                updateProfMessage(profMsgId, errorText, isStreaming = false, isError = true)
                _classroomState.value = _classroomState.value.copy(isTutorResponding = false)
            }
        }
    }

    private fun updateProfMessage(id: String, text: String, isStreaming: Boolean, isError: Boolean) {
        val updated = _classroomState.value.tutorMessages.map { msg ->
            if (msg.id == id) msg.copy(text = text, isStreaming = isStreaming, isError = isError)
            else msg
        }
        _classroomState.value = _classroomState.value.copy(tutorMessages = updated)
    }

    fun saveToNotebook(
        title: String,
        germanPhrase: String,
        spanishMeaning: String,
        phoneticGuide: String,
        personalNote: String,
        category: String
    ) {
        viewModelScope.launch {
            notebookDao.insert(
                NotebookEntryEntity(
                    title = title.trim(),
                    germanPhrase = germanPhrase.trim(),
                    spanishMeaning = spanishMeaning.trim(),
                    phoneticGuide = phoneticGuide.trim(),
                    personalNote = personalNote.trim(),
                    category = category
                )
            )
        }
    }

    fun deleteNotebookEntry(id: Long) {
        viewModelScope.launch {
            notebookDao.deleteById(id)
        }
    }

    fun resetDemoProgress() {
        viewModelScope.launch {
            progressDao.clearPhases()
            progressDao.clearExercises()
            _classroomState.value = _classroomState.value.copy(
                currentPhase = PedagogicalPhase.VER,
                exerciseStates = emptyMap(),
                subtitleText = "Progreso de práctica reiniciado. Puedes repasar el Módulo 0 desde la fase VER."
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        voiceTutor.shutdown()
    }
}
