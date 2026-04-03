package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.auth.domain

import kotlinx.coroutines.flow.StateFlow

/**
 * Domain contract for biometric authentication and identity management.
 */
interface AuthRepository {
    val authState: StateFlow<AuthState>
    suspend fun authenticateFan()
}
