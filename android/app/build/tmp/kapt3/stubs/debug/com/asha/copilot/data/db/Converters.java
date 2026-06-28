package com.asha.copilot.data.db;

/**
 * Room [TypeConverter]s for complex types that cannot be stored natively in SQLite.
 *
 * Conversions provided:
 * - `List<String>` ↔ JSON string  (e.g. symptoms lists, tags)
 * - `Map<String, Long>` ↔ JSON string  (e.g. CRDT vector clocks)
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0007J \u0010\t\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007J\u001a\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J \u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/asha/copilot/data/db/Converters;", "", "()V", "gson", "Lcom/google/gson/Gson;", "fromStringList", "", "value", "", "fromStringLongMap", "", "", "toStringList", "toStringLongMap", "app_debug"})
public final class Converters {
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    public Converters() {
        super();
    }
    
    /**
     * Serialises a [List] of [String] to a compact JSON array string.
     *
     * @param value the list to convert, or `null`.
     * @return JSON string such as `["a","b"]`, or `null` if [value] is `null`.
     */
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String fromStringList(@org.jetbrains.annotations.Nullable()
    java.util.List<java.lang.String> value) {
        return null;
    }
    
    /**
     * Deserialises a JSON array string back into a `List<String>`.
     *
     * @param value JSON string, or `null`.
     * @return parsed list, or `null` if [value] is `null`.
     */
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<java.lang.String> toStringList(@org.jetbrains.annotations.Nullable()
    java.lang.String value) {
        return null;
    }
    
    /**
     * Serialises a `Map<String, Long>` (typically a CRDT vector clock) to JSON.
     *
     * @param value the map to convert, or `null`.
     * @return JSON object string such as `{"node1":3,"node2":7}`, or `null`.
     */
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String fromStringLongMap(@org.jetbrains.annotations.Nullable()
    java.util.Map<java.lang.String, java.lang.Long> value) {
        return null;
    }
    
    /**
     * Deserialises a JSON object string back into a `Map<String, Long>`.
     *
     * @param value JSON string, or `null`.
     * @return parsed map, or `null` if [value] is `null`.
     */
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.util.Map<java.lang.String, java.lang.Long> toStringLongMap(@org.jetbrains.annotations.Nullable()
    java.lang.String value) {
        return null;
    }
}