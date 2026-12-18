package com.aavarvd.runtime

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
