package com.jght.sjrqromx.business.sports.arena_flow_cmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform