package org.noman.memecreator.di

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.noman.memecreator.meme_editor.data.CacheStorageStrategy
import org.noman.memecreator.meme_editor.data.PlatformMemeExporter
import org.noman.memecreator.meme_editor.domain.MemeExporter
import org.noman.memecreator.meme_editor.domain.SaveToStorageStrategy
import org.noman.memecreator.meme_editor.presentation.util.PlatformShareSheet

actual val platformAppModule = module {
    factoryOf(::PlatformMemeExporter) bind MemeExporter::class
    factoryOf(::CacheStorageStrategy) bind SaveToStorageStrategy::class
    factoryOf(::PlatformShareSheet)
}