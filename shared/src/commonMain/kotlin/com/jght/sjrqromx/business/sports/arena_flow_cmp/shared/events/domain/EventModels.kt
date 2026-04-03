package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.events.domain

/**
 * Represents a stadium event.
 */
data class Event(
    val id: String,
    val title: String,
    val venueName: String,
    val date: String
)

/**
 * Represents a digital ticket for an event.
 */
data class Ticket(
    val id: String,
    val event: Event,
    val section: String,
    val row: String,
    val seat: String,
    val qrCodePayload: String,
    /**
     * Identifies if this is the user's personal ticket (Primary)
     * or a guest ticket. Only the primary ticket triggers Spatial Navigation.
     */
    val isPrimary: Boolean = false
)
