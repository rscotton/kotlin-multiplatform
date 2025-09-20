package com.bytemoxy.kotlinmultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform