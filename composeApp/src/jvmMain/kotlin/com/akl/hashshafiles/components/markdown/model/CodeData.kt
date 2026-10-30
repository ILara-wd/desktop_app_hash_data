package com.invex.one.uikit.components.developer.model


/** * Data class representing code data for the developer section.
 *
 * @property onePreview List of strings representing the preview of the code.
 * @property name Name of the code sample.
 * @property sampleCode List of strings representing the sample code.
 * @property codeViewer List of strings representing the code viewer content.
 */
data class CodeData(
    val onePreview: List<String>,
    val name: String,
    val sampleCode: List<String>,
    val codeViewer: List<String>
)
