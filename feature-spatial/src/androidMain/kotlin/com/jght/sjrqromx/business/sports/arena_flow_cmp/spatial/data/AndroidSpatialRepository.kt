package com.jght.sjrqromx.business.sports.arena_flow_cmp.spatial.data

import android.content.Context
import androidx.core.uwb.RangingParameters
import androidx.core.uwb.UwbAddress
import androidx.core.uwb.UwbComplexChannel
import androidx.core.uwb.UwbDevice
import androidx.core.uwb.UwbManager
import androidx.core.uwb.RangingResult
import com.jght.sjrqromx.business.sports.arena_flow_cmp.spatial.domain.SpatialRepository
import com.jght.sjrqromx.business.sports.arena_flow_cmp.spatial.domain.UwbPosition
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

class AndroidSpatialRepository(
    private val context: Context
) : SpatialRepository {

    private val uwbManager = UwbManager.createInstance(context)
    private val _positionFlow = MutableSharedFlow<UwbPosition>()
    override val positionFlow: SharedFlow<UwbPosition> = _positionFlow

    private var rangingJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.IO)

    override fun startScanning() {
        rangingJob?.cancel()
        rangingJob = scope.launch {
            val clientSession = uwbManager.clientSessionScope()
            
            // In a real scenario, these parameters would come from a BLE handshake
            // This is a simplified simulation for the example
            val partnerAddress = UwbAddress(byteArrayOf(0x01, 0x02))
            val complexChannel = UwbComplexChannel(9, 11)
            val partnerDevice = UwbDevice(partnerAddress)
            
            val params = RangingParameters(
                uwbConfigType = RangingParameters.CONFIG_UNICAST_DS_TWR,
                sessionId = 1234,
                subSessionId = 0,
                sessionKeyInfo = byteArrayOf(),
                complexChannel = complexChannel,
                peerDevices = listOf(partnerDevice),
                updateRate = RangingParameters.RANGING_UPDATE_RATE_AUTOMATIC
            )

            clientSession.prepareSession(params).collect { result ->
                when (result) {
                    is RangingResult.RangingResultPosition -> {
                        val pos = result.position
                        _positionFlow.emit(
                            UwbPosition(
                                distanceMeters = pos.distance?.value ?: 0f,
                                azimuthDegrees = pos.azimuth?.value,
                                elevationDegrees = pos.elevation?.value
                            )
                        )
                    }
                    else -> { /* Handle other cases */ }
                }
            }
        }
    }

    override fun stopScanning() {
        rangingJob?.cancel()
        rangingJob = null
    }
}
