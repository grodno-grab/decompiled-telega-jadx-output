package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Position {

    @SerializedName("offset")
    private final Integer offset;

    @SerializedName("priority")
    private final int priority;

    @SerializedName(Tracker.InviteAnalyticsConstants.PARAM_TYPE)
    private final Type type;

    public static /* synthetic */ Position copy$default(Position position, Type type, Integer num, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = position.type;
        }
        if ((i2 & 2) != 0) {
            num = position.offset;
        }
        if ((i2 & 4) != 0) {
            i = position.priority;
        }
        return position.copy(type, num, i);
    }

    public final Type component1() {
        return this.type;
    }

    public final Integer component2() {
        return this.offset;
    }

    public final int component3() {
        return this.priority;
    }

    public final Position copy(Type type, Integer num, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Position(type, num, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.type == position.type && Intrinsics.areEqual(this.offset, position.offset) && this.priority == position.priority;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Integer num = this.offset;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.priority);
    }

    public String toString() {
        return "Position(type=" + this.type + ", offset=" + this.offset + ", priority=" + this.priority + ")";
    }

    public Position(Type type, Integer num, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.offset = num;
        this.priority = i;
    }

    public final Type getType() {
        return this.type;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public /* synthetic */ Position(Type type, Integer num, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i2 & 2) != 0 ? 0 : num, (i2 & 4) != 0 ? 500 : i);
    }

    public final int getPriority() {
        return this.priority;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String value;
        public static final Type STICKY = new Type("STICKY", 0, "sticky");
        public static final Type PINNED_CHATS = new Type("PINNED_CHATS", 1, "pinned_chats");
        public static final Type UNPINNED_CHATS = new Type("UNPINNED_CHATS", 2, "unpinned_chats");
        public static final Type FULLSCREEN = new Type("FULLSCREEN", 3, "fullscreen");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{STICKY, PINNED_CHATS, UNPINNED_CHATS, FULLSCREEN};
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
