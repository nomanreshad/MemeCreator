package org.noman.memecreator.meme_editor.data

import org.noman.memecreator.meme_editor.domain.SaveToStorageStrategy
import platform.Foundation.NSCachesDirectory
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSUserDomainMask

actual class CacheStorageStrategy : SaveToStorageStrategy {
    actual override fun getFilePath(fileName: String): String {
        val cachedDirectory = NSSearchPathForDirectoriesInDomains(
            directory = NSCachesDirectory,
            domainMask = NSUserDomainMask,
            expandTilde = true
        ).firstOrNull() as? String ?: throw IllegalStateException("Could not find cache directory")
        
        return "$cachedDirectory/$fileName"
    }
}