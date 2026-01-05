package com.company.tracking

import com.company.tracking.repository.ContainerRepository
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get

@SpringBootTest
@AutoConfigureMockMvc
class ContainerEndpointTest {

    @Autowired
    lateinit var mockMvc: MockMvc

    @MockBean
    lateinit var containerRepository: ContainerRepository

    @Test
    fun `returns 503 when db is slow`() {

        `when`(containerRepository.findById(123))
            .thenThrow(RuntimeException("DB timeout"))

        mockMvc.get("/containers/123") {
            with(
                jwt().jwt { jwt ->
                    jwt.claim("client_id", "test-client")
                }
            )
        }.andExpect {
            status { isServiceUnavailable() }
        }
    }
}
