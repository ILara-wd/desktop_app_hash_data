package com.invex.one.uikit.components.developer.model.markdown

/**
 * Esta interfaz sellada representa un elemento de Markdown.
 *
 * Cada implementación define cómo renderizar un componente específico de Markdown
 * utilizando el método `render`, que agrega la representación al `StringBuilder` proporcionado.
 */
sealed interface MarkdownElement {
    fun render(builder: StringBuilder)
}
