package com.invex.one.uikit.components.developer.core

import com.akl.hashshafiles.util.Constants.ONE
import com.akl.hashshafiles.util.Constants.ZERO
import com.invex.one.uikit.components.developer.model.markdown.Link

/**
 * Processes markdown lines containing links.
 *
 * This class identifies lines that represent markdown links in the format `[text](url)`,
 * extracts the link text and URL, and adds them to the provided `MarkdownBuilder` as `Link` objects.
 *
 * Implements `MarkdownLineProcessor`.
 */
class LinkProcessor : MarkdownLineProcessor {
    override fun canProcessLine(line: String): Boolean = line.startsWith("[") && line.contains("](")

    override fun processLine(line: String, builder: MarkdownBuilder) {
        val parts = line.split("](")
        val text = parts[ZERO].removePrefix("[").trim()
        val url = parts[ONE].removeSuffix(")").trim()
        builder.add(Link(text, url))
    }
}
