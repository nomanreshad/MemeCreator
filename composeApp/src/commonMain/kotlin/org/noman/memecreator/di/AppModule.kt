package org.noman.memecreator.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.noman.memecreator.meme_editor.presentation.MemeEditorViewModel

expect val platformAppModule: Module

val appModule = module { 
    viewModelOf(::MemeEditorViewModel)
    includes(platformAppModule)
}