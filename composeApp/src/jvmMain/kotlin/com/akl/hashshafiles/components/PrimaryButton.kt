package com.akl.hashshafiles.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import com.akl.hashshafiles.nav.PrimaryButtonParams
import com.akl.hashshafiles.theme.neutralWhite

/**
 * Componente de botón primario reutilizable.
 *
 * Muestra un botón con el texto proporcionado y ejecuta la acción indicada al hacer clic.
 *
 * @param text Texto que se mostrará en el botón.
 * @param onClick Acción a ejecutar cuando se presiona el botón.
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    primaryButtonParams: PrimaryButtonParams = PrimaryButtonParams(neutralWhite)
) {
    Row {
        Button(onClick = { onClick() }) {
            StyledText(
                text = text,
                style = TextStyle(color = primaryButtonParams.color)
            )
        }
    }
}
