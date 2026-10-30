package com.invex.one.uikit.components.developer.model.markdown

/**
 * Esta clase representa un elemento de una lista en formato markdown.
 *
 * Cada instancia contiene el texto del elemento y proporciona un método para renderizarlo
 * como una línea de lista en markdown, anteponiendo un guion al contenido.
 *
 * @property text El contenido del elemento de la lista.
 */
data class ListItem(val text: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("- $text\n")
    }
}
