package com.akl.hashshafiles.components

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.akl.hashshafiles.util.Constants.EMPTY
import com.akl.hashshafiles.util.Tools.copyToClipboard
import com.akl.hashshafiles.util.Tools.sha256
import com.akl.hashshafiles.util.Tools.showAlert

@Composable
@Preview
fun HashTextField() {
    var text by remember { mutableStateOf(EMPTY) }
    var hash by remember { mutableStateOf(EMPTY) }

    Column {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Introduce una cadena de texto") }
        )
        Button(onClick = { hash = sha256(text) }) {
            Text("Calcular SHA-256")
        }
        Text(
            modifier = Modifier.clickable {
                copyToClipboard(text = hash)
                showAlert(
                    message = "Texto Copiado!"
                )
            },
            text = "Hash SHA-256: $hash"
        )
    }
}
