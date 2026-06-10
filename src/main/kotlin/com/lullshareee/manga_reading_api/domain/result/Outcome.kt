package com.lullshareee.manga_reading_api.domain.result

sealed interface Outcome<out E, out A> {
    data class Success<A>(
        val value: A,
    ) : Outcome<Nothing, A>

    data class Failure<E>(
        val error: E,
    ) : Outcome<E, Nothing>
}
