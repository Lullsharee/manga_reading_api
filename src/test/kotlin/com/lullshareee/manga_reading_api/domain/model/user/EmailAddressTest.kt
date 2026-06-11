package com.lullshareee.manga_reading_api.domain.model.user

import com.lullshareee.manga_reading_api.domain.error.DomainError
import com.lullshareee.manga_reading_api.domain.result.Outcome
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class EmailAddressTest {
    @Test
    fun `EmailAddress test`() {
        val result = EmailAddress.create(" TEST@GMAIL.COM ")
        val success = assertIs<Outcome.Success<EmailAddress>>(result)
        assertEquals("test@gmail.com", success.value.value)
    }

    @Test
    fun `Email Address Test`() {
        val result = EmailAddress.create("${"a".repeat(243)}@example.com")
        val success = assertIs<Outcome.Success<EmailAddress>>(result)
        assertEquals("${"a".repeat(243)}@example.com", success.value.value)
    }

    @Test
    fun `Email Address Test Success`() {
        val result = EmailAddress.create("test@gmail.com")
        val success = assertIs<Outcome.Success<EmailAddress>>(result)
        assertEquals("test@gmail.com", success.value.value)
    }

    @Test
    fun `Email Address Test Failure for low length`() {
        val result = EmailAddress.create("")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }

    @Test
    fun `Email Address Test Failure not include @`() {
        val result = EmailAddress.create("testsgmail.com")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }

    @Test
    fun `Email Address too long`() {
        val result = EmailAddress.create("${"a".repeat(244)}@example.com")
        val failure = assertIs<Outcome.Failure<DomainError.ValidationError>>(result)
        assertIs<DomainError.ValidationError>(failure.error)
    }
}
