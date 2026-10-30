package com.akl.hashshafiles.components.markdown.data

object Code {

    val onePreview = """
    // Solo Para Componentes
    @OneComponentPreview
    
    // Un Dispositivo
    @OneMiniPreview
    @OneSmallPreview
    @OneNormalPreview
    @OneMediumPreview
    @OneLargePreview
    @OneFoldPreview
    @OneTabletPreview
    
    // Dispositivos Large & Medium
    @OneLargeDevicesPreview
    
    // Dispositivos Mini, Small & Normal
    @OneDevicesPreview
    
    // Dispositivos usados en
    // @OneDevicesPreview  & @OneLargeDevicesPreview
    @OneMultipleDevicesPreview
    
    // Dispositivos Fold & Tablet
    @OneXLDevicesPreview
    
    """.trimIndent()

    val name = "Maria"
    val sampleCode = """
    // Muestra un saludo personalizado
    fun saludo(nombre: String): String {
        val texto = "Hola, $name!"
        return texto
    }

    fun main() {
        println(saludo("María")) 
        // Saludo en consola
    }
""".trimIndent()

    val codeViewer = """
        @Composable
        fun CodeViewer(
            code: String,
            modifier: Modifier = Modifier,
            colors: CodeViewerColors = defaultCodeViewerColors()
        )
    """.trimIndent()

    val readme = """
FE AND: Actualización del componente ''

## 🎯 Objetivo:
Yo como Technical Lead Android requiero ...
cumpliendo con el diseño de Figma y asegurando que el componente sea custom en ... y respetando la segmentación de usuarios en ...

Se requiere ...

Tomando como base el código de ejemplo:

``` 
git checkout feature/artifact/1.0.[currentRelease]
```

- Componentes a mostrar en el app demo:
- Botón con el nombre del componente.
- Nuevo Card con el componente y sus variantes.

### Referencia visual:

[UI Kit](https://www.figma.com/)

[Caso de Uso](https://www.figma.com/)

## ✅ Criterios de aceptación:

- Tener la documentación en Confluence y en código.
- Tener el Unit Test del componente.
- Realizar archivo readme de la implementación del componente.
- La app demo debe representar el diseño de Figma respetando colores, tipografía, alineación e iconografía.
- Debe incluir todos los elementos visuales mencionados en la descripción.
- Debe considerar la segmentación de usuarios.


## 🧪 Aplica QA:  Sí (Elementos visuales)


### 🗒️ Notas adicionales:

- Completar el PULL_REQUEST_TEMPLATE
- Confluence: Url del componente y su información [Creación, Actualización]
- Integración de componente en app demo
- Evidencia del componente [Video y/o Capturas de pantalla]
- TAG de status de componente [NEW, UPDATE, DEPRECATED]
- Pull Request integrado en la rama integradora

### 📎 Adjuntar Evidencia:
- Url de la documentación de componente 
- Screenshot de los Unit Test success
- Screenshot y/o video de la evidencia del componente
- Screenshot | Actual | Figma | Demo |


### 🪾 Rama integradora

``` kotlin
git checkout feature/artifact/1.0.[currentRelease]
```
    """.trimIndent()

}
