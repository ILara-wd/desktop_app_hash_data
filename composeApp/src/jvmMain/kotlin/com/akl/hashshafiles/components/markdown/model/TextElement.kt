package com.invex.one.uikit.components.developer.model.markdown

/**
 * Clase que representa un elemento de texto en Markdown.
 *
 * Esta clase almacena el contenido de texto y lo renderiza agregándolo a un `StringBuilder`
 * seguido de dos saltos de línea, cumpliendo con el formato de párrafo en Markdown.
 *
 * @property text Contenido del elemento de texto.
 * @constructor Crea una nueva instancia de TextElement con el texto proporcionado.
 */
data class TextElement(val text: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("$text\n\n")
    }
}
