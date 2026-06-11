package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class HashedPasswordTest {
    @Test
    fun `hashedPassword test`() {
        val result = HashedPassword.create("test1234")
        val success = assertIs<Outcome.Success<HashedPassword>>(result)
        assertEquals("test1234", success.value.value)
    }

    @Test
    fun `hashedPassword test is not empty`() {
        val result = HashedPassword.create("")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }
}
