package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.Heading

/**
 * Procesa líneas de subencabezado en formato Markdown.
 *
 * Esta clase identifica líneas que comienzan con `## ` y las convierte en objetos `Heading`
 * con el nivel correspondiente y el texto extraído, agregándolos al `MarkdownBuilder`.
 *
 * @constructor Crea una instancia de SubheadingProcessor.
 */
class SubheadingProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.startsWith("## ")

    override fun processLine(line: String, builder: MarkdownBuilder) {
        val level = line.takeWhile { it == '#' }.length
        val text = line.removePrefix("## ").trim()
        builder.add(Heading(level, text))
    }
}
