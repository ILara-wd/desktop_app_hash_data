package com.invex.one.uikit.components.developer.model.markdown

/**
 * Esta clase representa un bloque de código en formato Markdown.
 * Permite encapsular un fragmento de código y renderizarlo utilizando la sintaxis de bloque de código de Markdown.
 *
 * @property code El contenido del código que será renderizado dentro del bloque.
 * @constructor Crea una nueva instancia de CodeBlock con el código proporcionado.
 */
data class CodeBlock(val code: String) : MarkdownElement {
    override fun render(builder: StringBuilder) {
        builder.append("```\n$code\n```\n")
    }
}
