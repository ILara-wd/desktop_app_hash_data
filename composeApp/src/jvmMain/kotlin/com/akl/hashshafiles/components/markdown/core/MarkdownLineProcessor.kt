package com.invex.one.uikit.components.developer.core

/**
 * Interface for processing individual lines of markdown text.
 *
 * Implementations should determine if a line can be processed and apply
 * specific transformations or parsing logic to the line, updating the
 * provided `MarkdownBuilder` as needed.
 *
 * @see MarkdownBuilder
 */
interface MarkdownLineProcessor {
    fun canProcessLine(line: String): Boolean
    fun processLine(line: String, builder: MarkdownBuilder)
}
