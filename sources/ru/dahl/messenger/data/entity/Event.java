package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Event {

    @SerializedName("created_at")
    private final Instant createdAt;
    private final long id;

    @SerializedName("event")
    private final Type type;

    public static /* synthetic */ Event copy$default(Event event, long j, Type type, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            j = event.id;
        }
        if ((i & 2) != 0) {
            type = event.type;
        }
        if ((i & 4) != 0) {
            instant = event.createdAt;
        }
        return event.copy(j, type, instant);
    }

    public final long component1() {
        return this.id;
    }

    public final Type component2() {
        return this.type;
    }

    public final Instant component3() {
        return this.createdAt;
    }

    public final Event copy(long j, Type type, Instant instant) {
        return new Event(j, type, instant);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        return this.id == event.id && this.type == event.type && Intrinsics.areEqual(this.createdAt, event.createdAt);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        Instant instant = this.createdAt;
        return iHashCode2 + (instant != null ? instant.hashCode() : 0);
    }

    public String toString() {
        return "Event(id=" + this.id + ", type=" + this.type + ", createdAt=" + this.createdAt + ")";
    }

    public Event(long j, Type type, Instant instant) {
        this.id = j;
        this.type = type;
        this.createdAt = instant;
    }

    public final long getId() {
        return this.id;
    }

    public final Type getType() {
        return this.type;
    }

    public final Instant getCreatedAt() {
        return this.createdAt;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Event.kt */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type WHITELIST_UPDATED = new Type("WHITELIST_UPDATED", 0, "whitelist_updated");
        private final String value;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{WHITELIST_UPDATED};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        private Type(String str, int i, String str2) {
            this.value = str2;
        }

        public final String getValue() {
            return this.value;
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }
}
