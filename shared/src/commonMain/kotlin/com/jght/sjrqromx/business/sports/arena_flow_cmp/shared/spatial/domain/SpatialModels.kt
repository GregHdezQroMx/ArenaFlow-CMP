package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.spatial.domain

/**
 * Represents the relative position of the fan to their seat.
 */
data class UwbPosition(
    val distanceMeters: Float,
    val azimuthDegrees: Float?,
    val elevationDegrees: Float? = null
)
