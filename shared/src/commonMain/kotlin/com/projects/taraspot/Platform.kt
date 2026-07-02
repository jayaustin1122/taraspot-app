package com.projects.taraspot

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform