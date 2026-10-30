package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.TextElement

/**
 * Procesa líneas de texto para construir elementos Markdown.
 *
 * Esta clase implementa la interfaz `MarkdownLineProcessor` y agrega cada línea no vacía
 * como un `TextElement` al `MarkdownBuilder`, eliminando espacios al inicio y al final.
 *
 * @constructor Crea una instancia vacía de TextProcessor.
 */
class TextProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.isNotBlank()

    override fun processLine(line: String, builder: MarkdownBuilder) {
        builder.add(TextElement(line.trim()))
    }
}
