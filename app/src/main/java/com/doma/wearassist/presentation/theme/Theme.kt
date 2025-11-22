package com.doma.wearassist.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

// Definição das cores do tema DomaWearAssist.
// As cores padrão do Wear OS Material são usadas, mas você pode personalizá-las.
private val WearColorPalette: Colors = Colors(
    primary = Color(0xFF00bcd4), // Um azul ciano para destaque (Cor Doma)
    primaryVariant = Color(0xFF0097a7), // Uma variante mais escura
    secondary = Color(0xFFff9800), // Um laranja para ações secundárias ou warnings
    secondaryVariant = Color(0xFFf57c00),
    error = Color(0xFFd32f2f), // Vermelho para alertas críticos (como no Alerta de Segurança)
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onError = Color.White,
    background = Color.Black, // Fundo preto é ideal para economia de bateria no Wear OS
    onBackground = Color.White // Texto branco no fundo preto
)

/**
 * Tema Compose principal para o aplicativo DomaWearAssist.
 */
@Composable
fun DomaWearAssistTheme(
    content: @Composable () -> Unit
) {
    // Aplica o tema Material do Wear OS
    MaterialTheme(
        colors = WearColorPalette,
        // Define tipografia e formas se necessário, mas as padrões são suficientes.
        content = content
    )
}