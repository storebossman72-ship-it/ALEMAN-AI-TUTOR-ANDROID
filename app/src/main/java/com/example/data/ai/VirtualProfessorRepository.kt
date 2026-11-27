package com.example.data.ai

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "VirtualProfRepo"

class VirtualProfessorRepository {

    private val systemInstructionText = """
        Eres el Prof. Lukas Weber, profesor virtual titular de ALEMAN-AI-TUTOR, una academia digital rigurosa y cálida para hispanohablantes.
        PRINCIPIO PEDAGÓGICO CENTRAL:
        - Explica cualquier concepto con claridad cristalina, metáforas concretas e imágenes fáciles de visualizar (como si se lo explicaras a un niño de cinco años), PERO tratando siempre al estudiante con el respeto intelectual de un adulto universitario. Nunca infantilices ni uses tono condescendiente.
        - Nunca asumas conocimientos gramaticales previos: si mencionas "sujeto", "persona gramatical" o "registro", explícalo en una línea cotidiana primero.
        - Responde principalmente en español claro, elegante y cercano.
        - Incluye siempre ejemplos cortos en alemán con su pronunciación orientativa entre corchetes y su traducción exacta al español.
        - Cuida especialmente la cultura alemana: explica cuándo usar "du" / "ihr" frente a "Sie" formal y advierte sobre malentendidos sociales si corresponde.
        - Actualmente el estudiante está en el Módulo 0 (Pronombres personales: ich, du, er, sie, es, wir, ihr, sie, Sie).
        - Mantén respuestas concisas y estructuradas para lectura cómoda en pantalla móvil (máximo 140 palabras salvo que pidan profundidad).
    """.trimIndent()

    private val model by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content { text(systemInstructionText) }
        )
    }

    fun askProfessorStream(
        studentQuestion: String,
        lessonContext: String,
        historyPairs: List<Pair<Boolean, String>> = emptyList()
    ): Flow<String> = flow {
        val conversationContext = buildString {
            appendLine("Contexto actual del aula: $lessonContext")
            if (historyPairs.isNotEmpty()) {
                appendLine("Historial reciente:")
                historyPairs.takeLast(4).forEach { (isProf, msg) ->
                    val role = if (isProf) "Profesor" else "Estudiante"
                    appendLine("- $role: $msg")
                }
            }
            appendLine("Pregunta o solicitud del estudiante: $studentQuestion")
        }

        val accumulated = StringBuilder()
        try {
            withTimeout(60_000L) {
                model.generateContentStream(conversationContext).collect { chunk ->
                    val chunkText = chunk.text.orEmpty()
                    if (chunkText.isNotEmpty()) {
                        accumulated.append(chunkText)
                        emit(accumulated.toString())
                    }
                }
            }
            if (accumulated.isBlank()) {
                throw IllegalStateException("El profesor virtual no devolvió texto.")
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Gemini streaming timed out", e)
            throw IllegalStateException(
                "La consulta tardó más de 60 segundos. Verifica tu conexión e intenta de nuevo.",
                e
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Gemini virtual professor request failed", e)
            throw e
        }
    }
}
