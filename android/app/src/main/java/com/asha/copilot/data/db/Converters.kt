package com.asha.copilot.data.db

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Room [TypeConverter]s for complex types that cannot be stored natively in SQLite.
 *
 * Conversions provided:
 * - `List<String>` ↔ JSON string  (e.g. symptoms lists, tags)
 * - `Map<String, Long>` ↔ JSON string  (e.g. CRDT vector clocks)
 */
class Converters {

    private val gson = Gson()

    // ── List<String> ↔ JSON ─────────────────────────────────────────────

    /**
     * Serialises a [List] of [String] to a compact JSON array string.
     *
     * @param value the list to convert, or `null`.
     * @return JSON string such as `["a","b"]`, or `null` if [value] is `null`.
     */
    @TypeConverter
    fun fromStringList(value: List<String>?): String? =
        value?.let { gson.toJson(it) }

    /**
     * Deserialises a JSON array string back into a `List<String>`.
     *
     * @param value JSON string, or `null`.
     * @return parsed list, or `null` if [value] is `null`.
     */
    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        if (value == null) return null
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, type)
    }

    // ── Map<String, Long> ↔ JSON ────────────────────────────────────────

    /**
     * Serialises a `Map<String, Long>` (typically a CRDT vector clock) to JSON.
     *
     * @param value the map to convert, or `null`.
     * @return JSON object string such as `{"node1":3,"node2":7}`, or `null`.
     */
    @TypeConverter
    fun fromStringLongMap(value: Map<String, Long>?): String? =
        value?.let { gson.toJson(it) }

    /**
     * Deserialises a JSON object string back into a `Map<String, Long>`.
     *
     * @param value JSON string, or `null`.
     * @return parsed map, or `null` if [value] is `null`.
     */
    @TypeConverter
    fun toStringLongMap(value: String?): Map<String, Long>? {
        if (value == null) return null
        val type = object : TypeToken<Map<String, Long>>() {}.type
        return gson.fromJson(value, type)
    }
}

