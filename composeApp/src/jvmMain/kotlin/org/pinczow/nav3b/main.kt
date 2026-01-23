package org.pinczow.nav3b

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "CMPNav3Basics",
    ) {
        App()
    }
}