package com.asha.copilot.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

/**
 * A generic class that encapsulates the **Network-Bound Resource** pattern
 * for an offline-first architecture.
 *
 * Data flow:
 * 1. Emit cached data from Room immediately (`Loading` state).
 * 2. Decide whether a network fetch is needed ([shouldFetch]).
 * 3. If yes → call the API ([createCall]), persist the result ([saveCallResult]),
 *    then re-emit from Room.
 * 4. On network error → emit the stale cache with the error attached.
 *
 * Subclasses override the four abstract hooks; the rest is handled here.
 *
 * @param ResultType  the domain / entity type exposed to the UI.
 * @param RequestType the raw API response type (may differ from [ResultType]).
 */
abstract class NetworkBoundResource<ResultType, RequestType> {

    /**
     * The single observable [Flow] that the UI layer collects.
     * Emits [Resource] wrappers so consumers can react to loading / success / error.
     */
    fun asFlow(): Flow<Resource<ResultType>> = flow {
        emit(Resource.Loading())

        val dbValue = loadFromDb().first()

        if (shouldFetch(dbValue)) {
            emit(Resource.Loading(dbValue))
            try {
                val apiResponse = createCall()
                saveCallResult(apiResponse)
                emitAll(loadFromDb().map { Resource.Success(it) })
            } catch (e: Exception) {
                emitAll(loadFromDb().map { Resource.Error(e.message ?: "Unknown error", it) })
            }
        } else {
            emitAll(loadFromDb().map { Resource.Success(it) })
        }
    }

    // ── Abstract hooks ──────────────────────────────────────────────────

    /**
     * Loads data from the local Room database.
     * Must return a [Flow] so Room can push table-change notifications.
     */
    protected abstract fun loadFromDb(): Flow<ResultType>

    /**
     * Decides whether a network fetch should be attempted.
     *
     * @param data the current cached value (may be `null` for first load).
     */
    protected abstract fun shouldFetch(data: ResultType?): Boolean

    /**
     * Performs the actual network call. This is a suspend function so it
     * can be backed by Retrofit, Ktor, or any coroutine-based HTTP client.
     */
    protected abstract suspend fun createCall(): RequestType

    /**
     * Persists the network response into Room.
     */
    protected abstract suspend fun saveCallResult(item: RequestType)
}

/**
 * A lightweight wrapper that pairs data with a loading / error state.
 *
 * @param T the payload type.
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    /** Initial / in-progress state; [data] may carry stale cache. */
    class Loading<T>(data: T? = null) : Resource<T>(data)

    /** Network or cache fetch succeeded. */
    class Success<T>(data: T?) : Resource<T>(data)

    /** An error occurred; [data] may still carry stale cache. */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
}

