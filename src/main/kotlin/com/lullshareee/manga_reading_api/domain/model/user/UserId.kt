package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome

@JvmInline
value class UserId private constructor(
    val value: Long,
) {
    companion object {
        fun create(value: Long): Outcome<DomainError, UserId> =
            if (value >= 1) {
                Outcome.Success(UserId(value))
            } else {
                Outcome.Failure(
                    DomainError.ValidationError("UserId must be at least 1"),
                )
            }
    }
}
