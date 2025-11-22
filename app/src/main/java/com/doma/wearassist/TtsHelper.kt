package com.doma.wearassist

import android.content.Context
import android.media.AudioManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import java.util.Locale

class TtsHelper(context: Context) : TextToSpeech.OnInitListener {

    private val tts: TextToSpeech
    private val audioManager: AudioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    companion object {
        private const val TAG = "TtsHelper"
    }

    init {
        // Inicializa o serviço TTS
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            // Define o idioma para Português do Brasil (ou o idioma desejado)
            val result = tts.setLanguage(Locale("pt", "BR"))

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e(TAG, "Idioma não suportado ou dados ausentes.")
            } else {
                Log.d(TAG, "TTS inicializado com sucesso.")
            }
        } else {
            Log.e(TAG, "Falha na inicialização do TTS: $status")
        }
    }

    /**
     * Fala o texto fornecido.
     * Define o stream de áudio para mídia para garantir o roteamento correto
     * para alto-falantes ou Bluetooth.
     */
    fun speak(text: String) {
        if (tts.isSpeaking) {
            tts.stop()
        }

        // Define os parâmetros de áudio para garantir que o TTS use o stream de MÚSICA
        // que é o mais adequado para roteamento (alto-falantes, fones de ouvido Bluetooth, etc.)
        val params = android.os.Bundle()
        params.putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, AudioManager.STREAM_MUSIC)

        // Se a detecção de Bluetooth for necessária, ela seria acionada aqui antes do tts.speak()

        tts.speak(text, TextToSpeech.QUEUE_FLUSH, params, "utteranceId")
    }

    fun shutdown() {
        tts.stop()
        tts.shutdown()
    }
}