package com.company.tracking.controller

import com.company.tracking.model.ContainerState
import com.company.tracking.service.ContainerService
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/containers")
class ContainerController(
    private val service: ContainerService
) {

    @GetMapping("/{id}")
    fun getContainer(
        @PathVariable id: String,
        authentication: JwtAuthenticationToken
    ): ContainerState {
        val clientId = authentication.token.claims["client_id"] as String
        return service.getContainer(id, clientId)
    }
}