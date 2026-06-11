package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome

@JvmInline
value class EmailAddress private constructor(
    val value: String,
) {
    companion object {
        fun create(value: String): Outcome<DomainError, EmailAddress> {
            val normalized = value.trim().lowercase()
            if (normalized.isEmpty()) {
                return Outcome.Failure(
                    DomainError.ValidationError("Email address must not be empty"),
                )
            }
            if (normalized.length >
                255
            ) {
                return Outcome.Failure(DomainError.ValidationError("Email address is too long"))
            }
            if (!normalized.contains(
                    "@",
                )
            ) {
                return Outcome.Failure(DomainError.ValidationError("Email address must contain @"))
            }
            return Outcome.Success(EmailAddress(normalized))
        }
    }
}
