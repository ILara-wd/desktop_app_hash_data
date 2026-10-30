package com.invex.one.uikit.components.developer.model.markdown

/**
 * Clase que representa un elemento de enlace en Markdown.
 *
 * Almacena el texto visible y la URL a la que apunta el enlace.
 * Implementa la interfaz `MarkdownElement` y sobrescribe el método `render`
 * para generar la sintaxis Markdown correspondiente: \[texto\](url).
 *
 * @property text Texto que se muestra en el enlace.
 * @property url Dirección URL a la que apunta el enlace.
 */
data class Link(val text: String, val url: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("[$text]($url)")
    }
}
