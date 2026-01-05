package com.company.tracking.model

import java.time.Instant

data class ContainerState(
    val containerId: String,
    val clientId: String,
    val status: String?,
    val eta: Instant?,
    val etd: Instant?
)
