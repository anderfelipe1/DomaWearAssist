package com.doma.wearassist

import android.content.Context
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.util.Log

class AudioDeviceChecker(context: Context) {

    private val audioManager: AudioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    companion object {
        private const val TAG = "AudioDeviceChecker"
    }

    /**
     * Verifica se há um dispositivo de áudio Bluetooth (como fones de ouvido) conectado e ativo.
     * @return true se um dispositivo de áudio Bluetooth estiver conectado, false caso contrário.
     */
    fun isBluetoothHeadsetConnected(): Boolean {
        val devices = audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS)

        for (device in devices) {
            if (device.type == AudioDeviceInfo.TYPE_BLUETOOTH_A2DP ||
                device.type == AudioDeviceInfo.TYPE_BLUETOOTH_SCO) {

                Log.d(TAG, "Fone de ouvido Bluetooth encontrado.")
                return true
            }
        }
        Log.d(TAG, "Nenhum fone de ouvido Bluetooth encontrado. Usando alto-falante padrão.")
        return false
    }

    /**
     * Você pode adicionar aqui uma lógica mais avançada, como forçar o roteamento,
     * mas o uso do STREAM_MUSIC no TtsHelper geralmente gerencia isso automaticamente.
     */
}