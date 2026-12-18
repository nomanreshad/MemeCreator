package org.noman.memecreator

import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.noman.memecreator.core.presentation.NavigationRoot
import org.noman.memecreator.core.theme.MemeCreatorTheme

@Composable
@Preview
fun App() {
    MemeCreatorTheme {
        NavigationRoot()
    }
}