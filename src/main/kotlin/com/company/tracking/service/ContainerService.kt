package com.company.tracking.service

import com.company.tracking.model.ContainerEntity
import com.company.tracking.model.ContainerState
import com.company.tracking.repository.ContainerRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker

@Service
class ContainerService(
    private val repository: ContainerRepository
) {

    @CircuitBreaker(name = "db", fallbackMethod = "fallback")
    fun getContainer(containerId: String, clientId: String): ContainerState {
        val containerEntity = repository.findByContainerId(containerId)?.also {
            validateAuthorization(it, clientId)
        } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

        return with(containerEntity) {
            ContainerState(
                containerId = containerId,
                clientId = clientId,
                status = status,
                eta = eta,
                etd = etd
            )
        }
    }

    fun fallback(containerId: String, clientId: String, ex: Exception): ContainerState {
        throw ResponseStatusException(
            HttpStatus.SERVICE_UNAVAILABLE,
            "Temporary unavailable"
        )
    }


    private fun validateAuthorization(container: ContainerEntity, jwtClientId: String) {
        if (container.clientId != jwtClientId) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED)
        }
    }
}