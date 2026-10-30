package com.invex.one.uikit.components.developer.core

import com.invex.one.uikit.components.developer.model.markdown.MarkdownElement

/**
 * MarkdownBuilder es responsable de analizar una lista de líneas de markdown y convertirlas
 * en una lista estructurada de objetos MarkdownElement utilizando instancias de MarkdownLineProcessor.
 *
 * - Recibe el contenido markdown como una lista de líneas y una lista de procesadores capaces de manejar diferentes elementos de markdown.
 * - Itera sobre cada línea, encuentra el procesador adecuado y delega el análisis.
 * - Almacena los elementos analizados en la propiedad `content` para su posterior renderizado.
 *
 * @property lines Lista de líneas de markdown a analizar.
 * @property lineProcessors Lista de procesadores para manejar sintaxis específica de markdown.
 * @constructor Inicializa el builder con las líneas y los procesadores.
 */
class MarkdownBuilder(
    internal val lines: List<String>,
    private val lineProcessors: List<MarkdownLineProcessor>
) {
    var lineIndex = -1

    internal val content = mutableListOf<MarkdownElement>()

    fun add(element: MarkdownElement) {
        content.add(element)
    }

    fun parse() {
        while (hasNextLine()) {
            val line = nextLine()
            val processor = lineProcessors.find { it.canProcessLine(line) }
            processor?.processLine(line, this) // Pass 'this' to the processor
        }
    }

    private fun hasNextLine(): Boolean = lineIndex + 1 < lines.size

    private fun nextLine(): String {
        lineIndex++
        return lines[lineIndex]
    }
}
