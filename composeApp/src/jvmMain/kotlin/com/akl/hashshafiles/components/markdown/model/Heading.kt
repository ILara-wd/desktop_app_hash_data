package com.invex.one.uikit.components.developer.model.markdown

/**
 * Clase que representa un elemento de encabezado en Markdown.
 *
 * Almacena el nivel del encabezado (por ejemplo, 1 para H1, 2 para H2, etc.)
 * y el texto que contiene. El método `render` genera la representación
 * Markdown del encabezado, anteponiendo el número adecuado de caracteres `#`
 * según el nivel y agregando el texto correspondiente.
 *
 * @property level Nivel del encabezado (1 para H1, 2 para H2, etc.)
 * @property text Texto del encabezado
 * @constructor Crea un encabezado con el nivel y texto especificados
 */
data class Heading(val level: Int, val text: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("#".repeat(level)).append(" $text\n\n")
    }
}
