package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.ListItemAsterisk

/**
  * Procesa líneas de Markdown que representan ítems de lista con asteriscos.
  *
  * Esta clase identifica líneas que comienzan con `**`, elimina los asteriscos y
  * agrega el texto procesado como un elemento de lista tipo asterisco al `MarkdownBuilder`.
  *
  * @constructor Crea un procesador de ítems de lista con asteriscos.
  */
class ListItemAsteriskProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.startsWith("**")

    override fun processLine(line: String, builder: MarkdownBuilder) {
        var text = line.removePrefix("**").trim()
        text = text.replace("**", "")
        builder.add(ListItemAsterisk(text))
    }
}
