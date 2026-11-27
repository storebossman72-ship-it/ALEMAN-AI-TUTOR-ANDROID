package com.example.domain.model

enum class PedagogicalPhase(
    val stepNumber: Int,
    val titleEs: String,
    val subtitleEs: String
) {
    VER(1, "VER", "Observa y escucha los pronombres reales"),
    ENTENDER(2, "ENTENDER", "Tabla gramatical y cortesía cultural"),
    DESCUBRIR(3, "DESCUBRIR", "Patrones clave y vocabulario esencial"),
    PRACTICAR(4, "PRACTICAR", "Ejercicios guiados con diagnóstico"),
    DEMOSTRAR(5, "DEMOSTRAR", "Evaluación y uso en contexto real")
}

enum class Competency(val labelEs: String, val descriptionEs: String) {
    ESCUCHAR("Escuchar", "Reconocimiento auditivo de pronombres y ritmo"),
    LEER("Leer", "Comprensión de pronombres y mayúscula formal"),
    ESCRIBIR("Escribir", "Selección y construcción escrita precisa"),
    HABLAR("Hablar", "Pronunciación orientativa y repetición oral"),
    GRAMATICA("Gramática", "Persona, número y concordancia básica"),
    VOCABULARIO("Vocabulario", "Pronombres y expresiones de presentación")
}

enum class LevelStatus {
    ACTIVE,
    UPCOMING
}

data class CefrLevelInfo(
    val code: String,
    val titleEs: String,
    val subtitleEs: String,
    val descriptionEs: String,
    val keyTopics: List<String>,
    val status: LevelStatus,
    val totalUnits: Int,
    val completedUnits: Int
)

data class PronounEntry(
    val id: String,
    val german: String,
    val spanish: String,
    val phoneticEs: String,
    val ipa: String,
    val numberLabel: String,
    val personLabel: String,
    val registerBadge: String,
    val simpleExplanation: String,
    val exampleDe: String,
    val exampleEs: String,
    val culturalTip: String
)

data class VocabularyItem(
    val id: String,
    val german: String,
    val spanish: String,
    val phoneticEs: String,
    val category: String,
    val exampleDe: String,
    val exampleEs: String
)

data class DiscoveryCard(
    val id: String,
    val questionEs: String,
    val simpleAnalogyEs: String,
    val academicRuleEs: String,
    val exampleDe: String,
    val exampleEs: String
)

data class CultureRegisterPoint(
    val situationEs: String,
    val recommendedPronoun: String,
    val germanPhrase: String,
    val spanishTranslation: String,
    val riskWarningEs: String
)

data class PedagogicalExercise(
    val id: String,
    val phase: PedagogicalPhase,
    val competency: Competency,
    val instructionEs: String,
    val contextEs: String,
    val promptDe: String,
    val promptEs: String,
    val audioCueDe: String?,
    val options: List<String>,
    val correctIndex: Int,
    val successExplanationEs: String,
    val errorExplanationEs: String,
    val translatedExampleDe: String,
    val translatedExampleEs: String,
    // Cuando el estudiante se equivoca, proponemos una práctica diferente para comprobar aprendizaje real
    val alternativeInstructionEs: String,
    val alternativePromptDe: String,
    val alternativeOptions: List<String>,
    val alternativeCorrectIndex: Int,
    val alternativeFeedbackEs: String
)

data class TutorChatMessage(
    val id: String,
    val isFromProfessor: Boolean,
    val text: String,
    val isStreaming: Boolean = false,
    val isError: Boolean = false
)
