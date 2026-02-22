package com.idraak.ai.foodassistant

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform