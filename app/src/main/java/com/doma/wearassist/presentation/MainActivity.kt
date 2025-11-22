package com.doma.wearassist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.wear.compose.material.*

class MainActivity : ComponentActivity() {

    private lateinit var ttsHelper: TtsHelper
    private lateinit var audioChecker: AudioDeviceChecker

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicializa o TTS e o verificador
        ttsHelper = TtsHelper(this)
        audioChecker = AudioDeviceChecker(this)

        setContent {
            WearApp(
                onSpeakClicked = {
                    val message = "Alerta, você tem um novo comando de voz."
                    ttsHelper.speak(message)
                },
                onCheckAudioClicked = {
                    val isConnected = audioChecker.isBluetoothHeadsetConnected()
                    val status = if (isConnected) "Fone de ouvido Bluetooth conectado." else "Usando alto-falante do relógio."
                    ttsHelper.speak(status)
                }
            )
        }
    }

    override fun onDestroy() {
        // Desliga o TTS quando a Activity é destruída
        ttsHelper.shutdown()
        super.onDestroy()
    }
}

@Composable
fun WearApp(onSpeakClicked: () -> Unit, onCheckAudioClicked: () -> Unit) {
    // ... (Seu código de UI do Compose aqui) ...

    // Exemplo de botão para falar
    Button(onClick = onSpeakClicked) {
        Text("🎙️ Falar Comando")
    }

    // Exemplo de botão para verificar o áudio
    Button(onClick = onCheckAudioClicked) {
        Text("🎧 Status do Áudio")
    }
}