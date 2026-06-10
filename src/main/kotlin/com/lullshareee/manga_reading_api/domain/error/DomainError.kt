package com.lullshareee.manga_reading_api.domain.error

sealed interface DomainError {
    data class ValidationError(
        val message: String,
    ) : DomainError
}
