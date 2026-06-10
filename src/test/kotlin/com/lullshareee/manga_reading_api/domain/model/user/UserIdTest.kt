package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class UserIdTest {
    @Test
    fun `verify UserId Success`() {
        val result = UserId.create(1)
        val success = assertIs<Outcome.Success<UserId>>(result)

        assertEquals(1L, success.value.value)
    }

    @Test
    fun `verify UserId Failure`() {
        val result = UserId.create(0)
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)

        assertIs<DomainError.ValidationError>(failure.error)
        assertEquals("UserId must be at least 1", failure.error.message)
    }

    @Test
    fun `verify UserId Failure for negative`() {
        val result = UserId.create(-1)
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)

        assertIs<DomainError.ValidationError>(failure.error)
        assertEquals("UserId must be at least 1", failure.error.message)
    }
}
