package com.company.tracking.model

import java.time.Instant

data class SourceReport(
    val source: String? = null,
    val status: String? = null,
    val eta: Instant? = null,
    val etd: Instant? = null,
    val confidence: Int? = null,
    val reportedAt: Instant? = null,
    val creationDate: Instant? = null
)