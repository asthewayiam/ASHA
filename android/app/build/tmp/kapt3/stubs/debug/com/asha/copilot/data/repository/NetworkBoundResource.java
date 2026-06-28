package com.asha.copilot.data.repository;

/**
 * A generic class that encapsulates the **Network-Bound Resource** pattern
 * for an offline-first architecture.
 *
 * Data flow:
 * 1. Emit cached data from Room immediately (`Loading` state).
 * 2. Decide whether a network fetch is needed ([shouldFetch]).
 * 3. If yes → call the API ([createCall]), persist the result ([saveCallResult]),
 *   then re-emit from Room.
 * 4. On network error → emit the stale cache with the error attached.
 *
 * Subclasses override the four abstract hooks; the rest is handled here.
 *
 * @param ResultType  the domain / entity type exposed to the UI.
 * @param RequestType the raw API response type (may differ from [ResultType]).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006J\u000e\u0010\b\u001a\u00028\u0001H\u00a4@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u00a4@\u00a2\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H$\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/asha/copilot/data/repository/NetworkBoundResource;", "ResultType", "RequestType", "", "()V", "asFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/asha/copilot/data/repository/Resource;", "createCall", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFromDb", "saveCallResult", "", "item", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldFetch", "", "data", "(Ljava/lang/Object;)Z", "app_debug"})
public abstract class NetworkBoundResource<ResultType extends java.lang.Object, RequestType extends java.lang.Object> {
    
    public NetworkBoundResource() {
        super();
    }
    
    /**
     * The single observable [Flow] that the UI layer collects.
     * Emits [Resource] wrappers so consumers can react to loading / success / error.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.asha.copilot.data.repository.Resource<ResultType>> asFlow() {
        return null;
    }
    
    /**
     * Loads data from the local Room database.
     * Must return a [Flow] so Room can push table-change notifications.
     */
    @org.jetbrains.annotations.NotNull()
    protected abstract kotlinx.coroutines.flow.Flow<ResultType> loadFromDb();
    
    /**
     * Decides whether a network fetch should be attempted.
     *
     * @param data the current cached value (may be `null` for first load).
     */
    protected abstract boolean shouldFetch(@org.jetbrains.annotations.Nullable()
    ResultType data);
    
    /**
     * Performs the actual network call. This is a suspend function so it
     * can be backed by Retrofit, Ktor, or any coroutine-based HTTP client.
     */
    @org.jetbrains.annotations.Nullable()
    protected abstract java.lang.Object createCall(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super RequestType> $completion);
    
    /**
     * Persists the network response into Room.
     */
    @org.jetbrains.annotations.Nullable()
    protected abstract java.lang.Object saveCallResult(RequestType item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}