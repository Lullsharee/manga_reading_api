package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome

@JvmInline
value class HashedPassword private constructor(
    val value: String,
) {
    companion object {
        fun create(value: String): Outcome<DomainError, HashedPassword> {
            if (value.isEmpty()) return Outcome.Failure(DomainError.ValidationError("Value cannot be empty"))
            return Outcome.Success(HashedPassword(value))
        }
    }
}
