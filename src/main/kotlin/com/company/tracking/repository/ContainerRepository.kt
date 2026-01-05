package com.company.tracking.repository

import com.company.tracking.model.ContainerEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ContainerRepository : JpaRepository<ContainerEntity, Long> {
    fun findByContainerId(containerId: String): ContainerEntity?
}