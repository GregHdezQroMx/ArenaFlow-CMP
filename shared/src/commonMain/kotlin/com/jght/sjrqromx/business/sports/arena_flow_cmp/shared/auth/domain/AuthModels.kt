package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.auth.domain

/**
 * Represents the fan's profile and security preferences.
 */
data class Fan(
    val id: String,
    val name: String,
    val email: String,
    val isBiometricsEnrolled: Boolean = false
)

/**
 * Sealed class for the Authentication and Authorization state.
 */
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Authenticated(val fan: Fan) : AuthState()
    object Unauthenticated : AuthState()
    data class Error(val message: String) : AuthState()
}
