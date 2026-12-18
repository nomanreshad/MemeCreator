package org.noman.memecreator.core.presentation

import memecreator.composeapp.generated.resources.Res
import memecreator.composeapp.generated.resources.allDrawableResources
import org.jetbrains.compose.resources.DrawableResource

data class MemeTemplate(
    val id: String,
    val drawable: DrawableResource
)

val memeTemplates = Res
    .allDrawableResources
    .filterKeys { key ->
        key.startsWith("meme_template")
    }
    .map { (key, value) ->
        MemeTemplate(
            id = key,
            drawable = value
        )
    }