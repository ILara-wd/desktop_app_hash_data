package com.invex.one.uikit.components.developer.model


/**
 * Modelo que representa palabras clave de código.
 *
 * @property keywords Lista de palabras clave utilizadas en el código.
 * @property types Lista de tipos de datos relevantes.
 * @property annotations Lista de anotaciones presentes en el código.
 * @constructor Crea una instancia de CodeKeywords con las listas especificadas.
 */
data class CodeKeywords(
    val keywords: List<String>,
    val types: List<String>,
    val annotations: List<String>

)