package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.CodeBlock


/**
 * Procesa bloques de código en texto Markdown.
 *
 * Detecta líneas que marcan el inicio y fin de un bloque de código (```),
 * recopila el contenido entre ellas y lo agrega como un objeto `CodeBlock`
 * al `MarkdownBuilder`.
 *
 * @constructor Crea una instancia vacía de CodeBlockProcessor.
 */
class CodeBlockProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line == "```"

    override fun processLine(line: String, builder: MarkdownBuilder) {
        val codeBlock = StringBuilder()
        var index = builder.lineIndex + 1 // Start from the next line

        while (index < builder.lines.size) {
            val nextLine = builder.lines[index]
            if (nextLine == "```") {
                builder.lineIndex = index // Update the line index in the builder
                break
            }
            codeBlock.appendLine(nextLine)
            index++
        }
        builder.add(CodeBlock(codeBlock.toString()))
    }
}
