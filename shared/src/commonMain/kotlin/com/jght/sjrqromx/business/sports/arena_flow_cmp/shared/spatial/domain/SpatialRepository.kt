package com.jght.sjrqromx.business.sports.arena_flow_cmp.shared.spatial.domain

import kotlinx.coroutines.flow.Flow

/**
 * Domain contract for high-precision indoor navigation using UWB.
 */
interface SpatialRepository {
    /**
     * Streams real-time positioning data relative to the target seat.
     */
    val positionFlow: Flow<UwbPosition>

    /**
     * Starts the hardware ranging session (BLE handshake + UWB).
     */
    fun startScanning()

    /**
     * Terminates the ranging session to optimize battery life.
     */
    fun stopScanning()
}
