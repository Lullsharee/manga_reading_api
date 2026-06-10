package com.lullshareee.manga_reading_api.presentation

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class HealthResponse(
    val status: HealthStatus,
)

enum class HealthStatus {
    UP,
}

@RequestMapping("/api")
@RestController
class HealthCheckController {
    @GetMapping("/health")
    fun index(): HealthResponse {
        return HealthResponse(status = HealthStatus.UP)
    }
}
