package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome

@JvmInline
value class RawPassword private constructor(
    val value: String,
) {
    companion object {
        fun create(value: String): Outcome<DomainError, RawPassword> {
            if (value.length < 8) return Outcome.Failure(DomainError.ValidationError("Password is too short"))
            if (value.length > 100) return Outcome.Failure(DomainError.ValidationError("Password too long"))
            return Outcome.Success(RawPassword(value))
        }
    }
}
