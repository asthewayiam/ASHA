package com.asha.copilot.data.sync

import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.entity.Visit
import com.asha.copilot.data.entity.VitalsRecord
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * CRDT (Conflict-free Replicated Data Type) merge utilities.
 *
 * ASHA Copilot runs offline-first on multiple devices (ASHA worker phone,
 * supervisor tablet, PHC desktop). When connectivity returns, conflicting
 * edits are reconciled using **vector clocks**:
 *
 * 1. If one clock *dominates* the other → the dominating version wins.
 * 2. If clocks are *concurrent* → fall back to latest `updatedAt` timestamp
 *    (last-writer-wins tie-breaker).
 * 3. After merge the resulting vector clock is the element-wise max of both.
 *
 * All functions are pure — they return new instances and have no side-effects.
 */
object CRDTMerge {

    private val gson = Gson()
    private val clockType = object : TypeToken<Map<String, Long>>() {}.type

    // ── Clock comparison result ─────────────────────────────────────────

    /** Outcome of comparing two vector clocks. */
    enum class ClockRelation {
        /** Clock A happened-before Clock B. */
        BEFORE,
        /** Clock A happened-after Clock B. */
        AFTER,
        /** Neither dominates — edits are concurrent. */
        CONCURRENT,
        /** Both clocks are identical. */
        EQUAL
    }

    // ── Vector-clock primitives ─────────────────────────────────────────

    /**
     * Deserialises a JSON object string into a vector clock map.
     *
     * @param json e.g. `{"node_a":3,"node_b":1}`
     * @return mutable map; empty map if [json] is blank or `{}`.
     */
    fun parseVectorClock(json: String): Map<String, Long> {
        if (json.isBlank() || json == "{}") return emptyMap()
        return gson.fromJson(json, clockType)
    }

    /**
     * Serialises a vector clock map to a compact JSON object string.
     */
    fun serializeVectorClock(clock: Map<String, Long>): String =
        gson.toJson(clock)

    /**
     * Compares two vector clocks according to the partial ordering:
     *
     * - `A < B`  (BEFORE)  iff ∀ k: A[k] ≤ B[k] and ∃ k: A[k] < B[k]
     * - `A > B`  (AFTER)   iff ∀ k: A[k] ≥ B[k] and ∃ k: A[k] > B[k]
     * - otherwise CONCURRENT (or EQUAL if identical)
     */
    fun compareClocks(
        a: Map<String, Long>,
        b: Map<String, Long>
    ): ClockRelation {
        val allKeys = a.keys + b.keys
        if (allKeys.isEmpty()) return ClockRelation.EQUAL

        var aHasGreater = false
        var bHasGreater = false

        for (key in allKeys) {
            val va = a.getOrDefault(key, 0L)
            val vb = b.getOrDefault(key, 0L)
            when {
                va > vb -> aHasGreater = true
                vb > va -> bHasGreater = true
            }
        }

        return when {
            aHasGreater && bHasGreater -> ClockRelation.CONCURRENT
            aHasGreater                -> ClockRelation.AFTER
            bHasGreater                -> ClockRelation.BEFORE
            else                       -> ClockRelation.EQUAL
        }
    }

    /**
     * Increments the counter for [nodeId] in the given clock and returns a
     * new map (the original is not mutated).
     *
     * @param clock  current vector clock.
     * @param nodeId stable device/node identifier.
     */
    fun incrementClock(
        clock: Map<String, Long>,
        nodeId: String
    ): Map<String, Long> {
        val mutable = clock.toMutableMap()
        mutable[nodeId] = (mutable[nodeId] ?: 0L) + 1L
        return mutable
    }

    /**
     * Computes the element-wise maximum of two vector clocks.
     * This is the merged clock after conflict resolution.
     */
    private fun mergeClocksMax(
        a: Map<String, Long>,
        b: Map<String, Long>
    ): Map<String, Long> {
        val merged = a.toMutableMap()
        for ((key, value) in b) {
            merged[key] = maxOf(merged.getOrDefault(key, 0L), value)
        }
        return merged
    }

    // ── Entity-level merge functions ────────────────────────────────────

    /**
     * Merges a locally-held [Patient] with an incoming remote copy.
     *
     * Resolution rules:
     * 1. Remote clock dominates local  → take remote.
     * 2. Local clock dominates remote  → keep local.
     * 3. Concurrent / equal            → take the one with latest `updatedAt`.
     *
     * The resulting record always carries the merged (max) vector clock.
     *
     * @param local  the version currently in the local Room DB.
     * @param remote the version received from the sync server.
     * @return the winning [Patient] with the merged vector clock.
     */
    fun mergePatient(local: Patient, remote: Patient): Patient {
        val localClock = parseVectorClock(local.vectorClock)
        val remoteClock = parseVectorClock(remote.vectorClock)
        val mergedClock = serializeVectorClock(mergeClocksMax(localClock, remoteClock))

        val winner = when (compareClocks(localClock, remoteClock)) {
            ClockRelation.BEFORE -> remote
            ClockRelation.AFTER  -> local
            ClockRelation.CONCURRENT,
            ClockRelation.EQUAL  -> {
                // Tie-breaker: latest updatedAt wins.
                if (remote.updatedAt >= local.updatedAt) remote else local
            }
        }
        return winner.copy(vectorClock = mergedClock, isSynced = true)
    }

    /**
     * Merges a locally-held [Visit] with an incoming remote copy.
     * Same resolution semantics as [mergePatient].
     */
    fun mergeVisit(local: Visit, remote: Visit): Visit {
        val localClock = parseVectorClock(local.vectorClock)
        val remoteClock = parseVectorClock(remote.vectorClock)
        val mergedClock = serializeVectorClock(mergeClocksMax(localClock, remoteClock))

        val winner = when (compareClocks(localClock, remoteClock)) {
            ClockRelation.BEFORE -> remote
            ClockRelation.AFTER  -> local
            ClockRelation.CONCURRENT,
            ClockRelation.EQUAL  -> {
                if (remote.updatedAt >= local.updatedAt) remote else local
            }
        }
        return winner.copy(vectorClock = mergedClock, isSynced = true)
    }

    /**
     * Merges a locally-held [VitalsRecord] with an incoming remote copy.
     * Same resolution semantics as [mergePatient].
     */
    fun mergeVitals(local: VitalsRecord, remote: VitalsRecord): VitalsRecord {
        val localClock = parseVectorClock(local.vectorClock)
        val remoteClock = parseVectorClock(remote.vectorClock)
        val mergedClock = serializeVectorClock(mergeClocksMax(localClock, remoteClock))

        val winner = when (compareClocks(localClock, remoteClock)) {
            ClockRelation.BEFORE -> remote
            ClockRelation.AFTER  -> local
            ClockRelation.CONCURRENT,
            ClockRelation.EQUAL  -> {
                if (remote.updatedAt >= local.updatedAt) remote else local
            }
        }
        return winner.copy(vectorClock = mergedClock, isSynced = true)
    }
}

