package com.example.data.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val TAG = "GermanVoiceTutor"

data class VoicePlaybackState(
    val isReady: Boolean = false,
    val isSpeaking: Boolean = false,
    val isPaused: Boolean = false,
    val currentText: String = "",
    val currentLanguageLabel: String = "DE",
    val speechRate: Float = 0.9f,
    val germanLocaleAvailable: Boolean = true,
    val statusNotice: String? = null
)

class GermanVoiceTutor(context: Context) {

    private val _state = MutableStateFlow(VoicePlaybackState())
    val state: StateFlow<VoicePlaybackState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var lastText: String = "Hallo! Ich bin dein Deutschlehrer."
    private var lastIsGerman: Boolean = true

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts
                val deSupport = engine?.isLanguageAvailable(Locale.GERMANY) ?: TextToSpeech.LANG_MISSING_DATA
                val germanReady = deSupport >= TextToSpeech.LANG_AVAILABLE
                engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _state.value = _state.value.copy(isSpeaking = true, isPaused = false)
                    }

                    override fun onDone(utteranceId: String?) {
                        _state.value = _state.value.copy(isSpeaking = false)
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _state.value = _state.value.copy(
                            isSpeaking = false,
                            statusNotice = "No se pudo reproducir el audio en este dispositivo."
                        )
                    }
                })
                _state.value = _state.value.copy(
                    isReady = true,
                    germanLocaleAvailable = germanReady,
                    statusNotice = if (!germanReady) {
                        "Voz alemana no descargada en el motor TTS del teléfono; se usará lectura aproximada."
                    } else null
                )
            } else {
                Log.w(TAG, "TextToSpeech initialization failed with status=$status")
                _state.value = _state.value.copy(
                    isReady = false,
                    statusNotice = "Motor de voz no disponible en este dispositivo."
                )
            }
        }
    }

    fun speakGerman(text: String) {
        lastText = text
        lastIsGerman = true
        speakInternal(text, Locale.GERMANY, "DE")
    }

    fun speakSpanish(text: String) {
        lastText = text
        lastIsGerman = false
        speakInternal(text, Locale.forLanguageTag("es-ES"), "ES")
    }

    fun repeatLast() {
        if (lastText.isNotBlank()) {
            if (lastIsGerman) speakGerman(lastText) else speakSpanish(lastText)
        }
    }

    fun pauseOrStop() {
        tts?.stop()
        _state.value = _state.value.copy(
            isSpeaking = false,
            isPaused = true
        )
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.5f, 1.2f)
        _state.value = _state.value.copy(speechRate = clamped)
        if (_state.value.isSpeaking) {
            repeatLast()
        }
    }

    private fun speakInternal(text: String, locale: Locale, langTag: String) {
        val engine = tts
        if (engine == null || !_state.value.isReady) {
            _state.value = _state.value.copy(
                currentText = text,
                currentLanguageLabel = langTag,
                statusNotice = "Audio en espera: motor TTS no disponible aquí."
            )
            return
        }
        val availability = engine.isLanguageAvailable(locale)
        if (availability >= TextToSpeech.LANG_AVAILABLE) {
            engine.language = locale
        }
        engine.setSpeechRate(_state.value.speechRate)
        _state.value = _state.value.copy(
            currentText = text,
            currentLanguageLabel = langTag,
            isPaused = false
        )
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
