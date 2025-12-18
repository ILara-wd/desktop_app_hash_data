package com.akl.hashshafiles.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.akl.hashshafiles.theme.neutralWhite

@Composable
fun paddingValuesDialog() = PaddingValues(vertical = 28.dp, horizontal = 32.dp)

/**
 * Floating dialog config
 *
 * @property title Título principal del diálogo, mostrado en texto centrado y destacado.
 * @property icon Recurso vectorial opcional que se muestra en la parte superior del diálogo.
 * @property iconSize Tamaño del ícono, expresado como recurso de dimensión.
 * @constructor Create empty Floating dialog config
 */
data class FloatingDialogConfig(
    val title: String,
    val icon: ImageVector? = null,
    val iconSize: Int = 95
)

@Composable
fun FloatingDialog(
    modifier: Modifier = Modifier,
    config: FloatingDialogConfig,
    contentPadding: PaddingValues = paddingValuesDialog(),
    body: @Composable () -> Unit,
    iconCustom: @Composable (() -> Unit)? = null,
    firstButton: @Composable (() -> Unit)? = null,
    secondButton: @Composable (() -> Unit)? = null,
) {
    Dialog(onDismissRequest = {}) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(
                    neutralWhite,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(paddingValues = contentPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                config.icon?.let {
                    Icon(
                        imageVector = config.icon,
                        contentDescription = "",
                        modifier = Modifier
                            .size(config.iconSize.dp)
                            .testTag(tag = "TAG_TEST"),
                        tint = Color.Unspecified
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
                iconCustom?.let {
                    it()
                    Spacer(modifier = Modifier.height(8.dp))
                }
                Text(
                    text = config.title,
                    //fontFamily = oneFontFamily,
                    //style = OneTypography.bodyMedium.copy(
                    //    fontWeight = FontWeight.Bold,
                    //    fontSize = OneTypography.displayMedium.fontSize
                    //),
                    //lineHeight = OneTypography.displayMedium.lineHeight,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(12.dp))
                body()
                Spacer(modifier = Modifier.height(24.dp))
                firstButton?.let {
                    it()
                }
                secondButton?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    it()
                }
            }
        }
    }
}
