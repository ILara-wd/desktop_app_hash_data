package com.invex.one.uikit.components.developer.model.markdown

/**
 * Clase que representa un elemento de lista en markdown utilizando un asterisco.
 *
 * Al llamar a `render`, agrega el texto del elemento precedido por un guion y un espacio,
 * seguido de un salto de línea, siguiendo el formato de listas en markdown.
 *
 * @property text Contenido del elemento de la lista.
 */
data class ListItemAsterisk(val text: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("- $text\n")
    }
}
