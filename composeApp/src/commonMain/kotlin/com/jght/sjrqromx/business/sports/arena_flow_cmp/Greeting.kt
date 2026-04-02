package com.jght.sjrqromx.business.sports.arena_flow_cmp

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}