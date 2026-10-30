package com.invex.one.uikit.components.developer.model

import androidx.compose.ui.graphics.Color

/**
 * CodeViewer model
 *
 * @property background
 * @property default
 * @property keyword
 * @property type
 * @property annotation
 * @property string
 * @property comment
 */
data class CodeViewerColors(
    val background: Color,
    val default: Color,
    val keyword: Color,
    val type: Color,
    val annotation: Color,
    val string: Color,
    val comment: Color
)
