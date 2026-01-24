package org.pinczow.nav3b

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.pinczow.nav3b.navigation.NavigationRoot

@Composable
fun App() {
    MaterialTheme {
        Scaffold { innerPadding ->
            NavigationRoot(
                modifier = Modifier
                    .padding(innerPadding)
            )
        }
    }
}