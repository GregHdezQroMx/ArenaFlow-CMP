package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.events.domain

import kotlinx.coroutines.flow.Flow

/**
 * Domain contract for managing stadium events and fan tickets.
 */
interface EventsRepository {
    fun getUpcomingEvents(): Flow<List<Event>>
    
    fun getActiveTickets(): Flow<List<Ticket>>
    
    suspend fun getTicketById(ticketId: String): Ticket?

    fun getTicketsByEvent(eventId: String): Flow<List<Ticket>>

    /**
     * Returns the primary ticket for a given event.
     */
    fun getPrimaryTicketForEvent(eventId: String): Flow<Ticket?>
}
