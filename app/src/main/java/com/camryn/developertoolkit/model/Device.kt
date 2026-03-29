package com.camryn.developertoolkit.model

import java.util.UUID

data class Device(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val brand: String,
    val category: String,
    val price: Double
)