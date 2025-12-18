package com.akl.hashshafiles.data

/**
 * Representa el hash de un archivo.
 *
 * @property name Nombre del archivo.
 * @property hash Valor hash calculado del archivo.
 * @property extension Extensión del archivo.
 * @property content Contenido del archivo.
 * @constructor Crea una instancia de FileHash.
 */
data class FileHash(
    val name: String,
    val hash: String,
    val extension: String,
    val content: String?
)
