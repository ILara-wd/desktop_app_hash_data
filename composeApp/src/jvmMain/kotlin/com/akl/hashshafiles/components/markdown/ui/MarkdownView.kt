package com.akl.hashshafiles.components.markdown.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.akl.hashshafiles.theme.OneTypography
import com.akl.hashshafiles.theme.codeViewerBackgroundDark
import com.akl.hashshafiles.theme.displayRegularLarge
import com.akl.hashshafiles.theme.neutralWhite
import com.akl.hashshafiles.util.Constants.MASK_DOT
import com.akl.hashshafiles.util.Constants.ONE
import com.akl.hashshafiles.util.Constants.TWO
import com.invex.one.uikit.components.developer.core.CodeBlockProcessor
import com.invex.one.uikit.components.developer.core.HeadingProcessor
import com.invex.one.uikit.components.developer.core.LinkProcessor
import com.invex.one.uikit.components.developer.core.ListItemAsteriskProcessor
import com.invex.one.uikit.components.developer.core.ListItemProcessor
import com.invex.one.uikit.components.developer.core.MarkdownBuilder
import com.invex.one.uikit.components.developer.core.SubheadingProcessor
import com.invex.one.uikit.components.developer.core.TextProcessor
import com.invex.one.uikit.components.developer.model.markdown.CodeBlock
import com.invex.one.uikit.components.developer.model.markdown.Heading
import com.invex.one.uikit.components.developer.model.markdown.Link
import com.invex.one.uikit.components.developer.model.markdown.ListItem
import com.invex.one.uikit.components.developer.model.markdown.ListItemAsterisk
import com.invex.one.uikit.components.developer.model.markdown.TextElement

/**
 * Vista de Markdown
 *
 * Renderiza contenido en formato Markdown utilizando diferentes procesadores de línea.
 *
 * @param markdown Cadena de texto en formato Markdown a mostrar.
 */
@Composable
fun MarkdownView(markdown: String) {
    val lines = markdown.lines()
    val lineProcessors =
        listOf(
            SubheadingProcessor(),
            HeadingProcessor(),
            ListItemProcessor(),
            LinkProcessor(),
            CodeBlockProcessor(),
            ListItemAsteriskProcessor(),
            TextProcessor()
        )
    val markdownBuilder = MarkdownBuilder(lines, lineProcessors)
    markdownBuilder.parse()
    LazyColumn(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxHeight(),
    ) {
        items(markdownBuilder.content.size) { index ->
            when (val element = markdownBuilder.content[index]) {
                is ListItemAsterisk -> {
                    MarkdownText(
                        text = element.text,
                        fontSize = displayRegularLarge.fontSize,
                        fontWeight = FontWeight.Bold
                    )
                }

                is TextElement -> {
                    MarkdownText(text = element.text)
                }

                is Heading -> {
                    val fontSize = when (element.level) {
                        ONE -> OneTypography.displayLarge.fontSize
                        TWO -> displayRegularLarge.fontSize
                        else -> OneTypography.bodySmall.fontSize
                    }
                    MarkdownText(text = element.text, fontSize = fontSize)
                }

                is ListItem -> {
                    MarkdownText(text = "$MASK_DOT ${element.text}")
                }

                is Link -> {
                    ClickableMarkdownLink(text = element.text, element.url)
                }

                is CodeBlock -> {
                    MarkdownCodeBlock(code = element.code)
                }
            }
        }
    }
}

/**
 * Texto Markdown
 *
 * Componente que muestra texto formateado según las reglas de Markdown.
 *
 * @param text Texto a mostrar.
 * @param fontSize Tamaño de fuente.
 * @param fontWeight Peso de la fuente.
 * @param color Color del texto.
 */
@Composable
fun MarkdownText(
    text: String,
    fontSize: TextUnit = 16.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    color: Color = Color.Black
) {
    Text(
        modifier = Modifier.padding(8.dp),
        text = text,
        fontWeight = fontWeight,
        fontSize = fontSize,
        color = color,
    )
}

/**
 * Bloque de código Markdown
 *
 * Componente que muestra un bloque de código formateado, útil para visualizar fragmentos de código en la vista Markdown.
 *
 * @param code Cadena de texto que representa el código a mostrar.
 */
@Composable
fun MarkdownCodeBlock(code: String) {
    Box(
        modifier = Modifier.padding(8.dp),
        content = {
            Surface(
                color = codeViewerBackgroundDark,
                modifier = Modifier.fillMaxWidth(),
                content = {
                    MarkdownText(
                        text = code,
                        color = neutralWhite,
                        fontSize = 19.sp
                    )
                }
            )
        }
    )
}

/**
 * Enlace Markdown clickeable
 *
 * Componente que renderiza un enlace en texto Markdown, permitiendo al usuario abrir la URL asociada al hacer clic.
 *
 * @param text Texto visible del enlace.
 * @param url Dirección URL que se abrirá al hacer clic.
 */
@Composable
fun ClickableMarkdownLink(text: String, url: String) {
/*
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { _ -> }

    LinkText(
        colorLink = typographyHyperlinksNavigationNow,
        linkTextData = listOf(
            LinkTextData(
                text = text,
                tag = text,
                annotation = url,
                onClick = { openUrlInBrowser(url, launcher) })
        ),
        linkStyle = SpanStyle(
            color = typographyHyperlinksNavigationNow,
            fontSize = OneTypography.displaySmall.fontSize
        )
    )*/
}