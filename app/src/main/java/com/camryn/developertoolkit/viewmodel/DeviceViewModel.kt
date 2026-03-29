package com.camryn.developertoolkit.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.camryn.developertoolkit.model.Device
import com.camryn.developertoolkit.model.sampleDevices

class DeviceViewModel : ViewModel() {
    private val _devices = MutableStateFlow(sampleDevices)
    val devices: StateFlow<List<Device>> = _devices.asStateFlow()

    fun addDevice(device: Device) {
        _devices.value = _devices.value + device
    }
}