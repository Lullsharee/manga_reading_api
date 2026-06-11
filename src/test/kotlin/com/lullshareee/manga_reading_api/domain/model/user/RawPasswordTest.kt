package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class RawPasswordTest {
    @Test
    fun `Raw Password Test`() {
        val result = RawPassword.create("test1234")
        val success = assertIs<Outcome.Success<RawPassword>>(result)
        assertEquals("test1234", success.value.value)
    }

    @Test
    fun `Raw Password limit length`() {
        val result = RawPassword.create("${"a".repeat(96)}1234")
        val success = assertIs<Outcome.Success<RawPassword>>(result)
        assertEquals("${"a".repeat(96)}1234", success.value.value)
    }

    @Test
    fun `Raw Password low length`() {
        val result = RawPassword.create("${"a".repeat(3)}1234")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }

    @Test
    fun `Raw Password too long length`() {
        val result = RawPassword.create("${"a".repeat(97)}1234")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }

    @Test
    fun `Raw Password include WhiteSpace`() {
        val result = RawPassword.create("test 1234")
        val success = assertIs<Outcome.Success<RawPassword>>(result)
        assertEquals("test 1234", success.value.value)
    }

    @Test
    fun `Raw Password not Cast String`() {
        val result = RawPassword.create("Test1234")
        val success = assertIs<Outcome.Success<RawPassword>>(result)
        assertEquals("Test1234", success.value.value)
    }
}
