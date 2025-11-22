package com.doma.wearassist

import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService
import android.util.Log
import java.nio.charset.StandardCharsets

/**
 * Serviço que escuta por eventos de mensagens vindas de outros dispositivos (celular).
 */
class AlertDataLayerListenerService : WearableListenerService() {

    private val ALERT_PATH = "/doma_alert_path"
    private lateinit var ttsHelper: TtsHelper

    override fun onCreate() {
        super.onCreate()
        ttsHelper = TtsHelper(this)
    }

    /**
     * Chamado quando o celular envia uma mensagem (alerta de segurança) para o relógio.
     */
    override fun onMessageReceived(messageEvent: MessageEvent) {
        if (messageEvent.path == ALERT_PATH) {

            val alertMessageBytes = messageEvent.data
            val alertMessage = String(alertMessageBytes, StandardCharsets.UTF_8)

            Log.i("DomaListener", "Alerta recebido do celular: $alertMessage")

            // 📢 Dispara o Text-to-Speech com a mensagem recebida (Alerta em Tempo Real)
            ttsHelper.speak("Alerta Doma urgente recebido: $alertMessage")

        } else {
            super.onMessageReceived(messageEvent)
        }
    }

    override fun onDataChanged(dataEventBuffer: DataEventBuffer) {
        // Implementação vazia, foco está em MessageEvents
    }

    override fun onDestroy() {
        ttsHelper.shutdown()
        super.onDestroy()
    }
}