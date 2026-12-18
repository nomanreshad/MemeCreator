package org.noman.memecreator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform