package com.company.tracking.model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "container_current_state")
class ContainerEntity(
    @Id
    val containerId: String,

    val clientId: String,

    val status: String?,
    val eta: Instant?,
    val etd: Instant?,
    val creationDate: Instant?,
    val lastUpdatedDate: Instant?
)
