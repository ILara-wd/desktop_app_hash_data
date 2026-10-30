package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.Heading

/**
 * Procesa líneas de encabezado en texto Markdown.
 *
 * Esta clase implementa `MarkdownLineProcessor` para identificar y procesar líneas que representan
 * encabezados en Markdown (líneas que comienzan con uno o más caracteres `#` seguidos de un espacio).
 * El método `canProcessLine` verifica si la línea es un encabezado, y `processLine` extrae el nivel
 * del encabezado y el texto, agregando un objeto `Heading` al `MarkdownBuilder`.
 *
 * @constructor Crea una instancia de HeadingProcessor.
 */
class HeadingProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.startsWith("# ")

    override fun processLine(line: String, builder: MarkdownBuilder) {
        val level = line.takeWhile { it == '#' }.length
        val text = line.removePrefix("# ").trim()
        builder.add(Heading(level, text))
    }
}
