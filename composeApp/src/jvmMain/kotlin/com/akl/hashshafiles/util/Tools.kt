package com.akl.hashshafiles.util

import com.akl.hashshafiles.data.FileHash
import com.akl.hashshafiles.util.Constants.CHAR_HASH
import com.akl.hashshafiles.util.Constants.EMPTY
import com.akl.hashshafiles.util.Constants.INSTANCE_MAC_HASH
import com.akl.hashshafiles.util.Constants.PRIVATE_KEY_SHARE
import com.akl.hashshafiles.util.Constants.SHA_256
import com.akl.hashshafiles.util.Tools.calculateHashMacSha256
import com.akl.hashshafiles.util.Tools.sha256
import com.google.gson.GsonBuilder
import java.io.File
import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import javax.swing.JFileChooser

object Tools {

    /**
     * Abre un cuadro de diálogo para que el usuario seleccione un archivo y calcula el HMAC-SHA256 del archivo seleccionado usando una clave compartida.
     *
     * @return El hash HMAC-SHA256 en formato hexadecimal si se selecciona un archivo, o null si la operación es cancelada.
     */
    fun selectFileAndCalculateHash(): FileHash? {
        val fileChooser = JFileChooser()
        val result = fileChooser.showOpenDialog(null)
        return if (result == JFileChooser.APPROVE_OPTION) {
            val file = fileChooser.selectedFile
            val hash = sha256File(file)
            FileHash(
                name = file.name,
                hash = hash,
                extension = file.extension,
                content = file.readText()
            )
        } else {
            null
        }
    }

    /**
     * Calcula el HMAC-SHA256 de un archivo usando una clave compartida.
     *
     * @param file Archivo sobre el que se calculará el hash.
     * @param privateKey Clave secreta utilizada para calcular el HMAC-SHA256. Por defecto es una cadena predefinida.
     * @return Hash HMAC-SHA256 en formato hexadecimal.
     */
    fun calculateHashMacSha256(file: File, privateKey: String = PRIVATE_KEY_SHARE): String {
        val mac = Mac.getInstance(INSTANCE_MAC_HASH)
        val clave = SecretKeySpec(privateKey.toByteArray(), INSTANCE_MAC_HASH)
        mac.init(clave)
        val bytesFile = file.readBytes()
        val hash = mac.doFinal(bytesFile)
        return hash.joinToString(EMPTY) { CHAR_HASH.format(it) }
    }

    /**
     * Calcula el HMAC-SHA256 de un texto usando una clave compartida.
     *
     * @param text Texto sobre el que se calculará el hash.
     * @param privateKey Clave secreta utilizada para calcular el HMAC-SHA256. Por defecto es una cadena predefinida.
     * @return Hash HMAC-SHA256 en formato hexadecimal.
     */
    fun calculateHashMacSha256Text(text: String, privateKey: String = PRIVATE_KEY_SHARE): String {
        val mac = Mac.getInstance(INSTANCE_MAC_HASH)
        val clave = SecretKeySpec(privateKey.toByteArray(), INSTANCE_MAC_HASH)
        mac.init(clave)
        val hash = mac.doFinal(text.toByteArray())
        return hash.joinToString(EMPTY) { CHAR_HASH.format(it) }
    }

    /**
     * Calcula el hash SHA-256 de un archivo.
     *
     * @param file Archivo del cual se calculará el hash.
     * @return Hash SHA-256 en formato hexadecimal.
     */
    fun sha256File(file: File): String {
        val bytes = MessageDigest.getInstance(SHA_256).digest(file.readBytes())
        return bytes.joinToString(EMPTY) { CHAR_HASH.format(it) }
    }

    /**
     * Calcula el hash SHA-256 de una cadena de texto.
     *
     * @param input Cadena de texto a la que se le calculará el hash.
     * @return Hash SHA-256 en formato hexadecimal.
     */
    fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance(SHA_256).digest(input.toByteArray())
        return bytes.joinToString(EMPTY) { CHAR_HASH.format(it) }
    }

    /**
     * Convierte cualquier objeto a una cadena JSON con formato legible (pretty print).
     *
     * @receiver Objeto a serializar.
     * @return Cadena JSON con formato legible.
     */
    fun Any.toPrettyPrinting(): String {
        val gson = GsonBuilder().setPrettyPrinting().create()
        return gson.toJson(this)
    }

    /**
     * Copia el texto proporcionado al portapapeles del sistema.
     *
     * @param text Texto a copiar.
     */
    fun copyToClipboard(text: String) {
        val clipboard = java.awt.Toolkit.getDefaultToolkit().systemClipboard
        val selection = java.awt.datatransfer.StringSelection(text)
        clipboard.setContents(selection, null)
    }

/**
     * Muestra una alerta con un mensaje usando un cuadro de diálogo.
     *
     * @param message Mensaje a mostrar en la alerta.
     */
    fun showAlert(message: String) {
        javax.swing.JOptionPane.showMessageDialog(null, message, "Alerta", javax.swing.JOptionPane.INFORMATION_MESSAGE)
    }


}

fun main() {
    print("Introduce una cadena de texto: ")
    val input = readLine() ?: ""
    val hash = sha256(input)
    println("Hash SHA-256: $hash")
}

fun TestImpl(): String {
    val archivo = File("ruta/del/archivo.txt")
    val clave = PRIVATE_KEY_SHARE
    val hash = calculateHashMacSha256(archivo, clave)
    println("HMAC-SHA256: $hash")
    return hash
}


fun crearArchivoDeTest() {
    val archivo = File("ruta/del/archivo.txt")
    archivo.parentFile.mkdirs() // Crea los directorios si no existen
    archivo.writeText("Este es un archivo de prueba para el hash.")
}
