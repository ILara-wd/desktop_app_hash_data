package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.ListItem

/**
 * Procesador de elementos de lista en Markdown.
 *
 * Esta clase identifica y procesa líneas que representan elementos de lista
 * (aquellas que comienzan con "- ") y las agrega al constructor de Markdown.
 *
 * @constructor Crea una instancia vacía del procesador de elementos de lista.
 */
class ListItemProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.startsWith("- ")

    override fun processLine(line: String, builder: MarkdownBuilder) {
        val text = line.removePrefix("- ").trim()
        builder.add(ListItem(text))
    }
}
