package org.pinczow.nav3b

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform