package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BodyAction {

    @SerializedName(Tracker.InviteAnalyticsConstants.PARAM_TYPE)
    private final Type type;

    @SerializedName("value")
    private final String value;

    public static /* synthetic */ BodyAction copy$default(BodyAction bodyAction, Type type, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            type = bodyAction.type;
        }
        if ((i & 2) != 0) {
            str = bodyAction.value;
        }
        return bodyAction.copy(type, str);
    }

    public final Type component1() {
        return this.type;
    }

    public final String component2() {
        return this.value;
    }

    public final BodyAction copy(Type type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new BodyAction(type, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BodyAction)) {
            return false;
        }
        BodyAction bodyAction = (BodyAction) obj;
        return this.type == bodyAction.type && Intrinsics.areEqual(this.value, bodyAction.value);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BodyAction(type=" + this.type + ", value=" + this.value + ")";
    }

    public BodyAction(Type type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = str;
    }

    public /* synthetic */ BodyAction(Type type, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : str);
    }

    public final Type getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String value;
        public static final Type OPEN_URL = new Type("OPEN_URL", 0, "open_url");
        public static final Type NAV_TO_SCREEN = new Type("NAV_TO_SCREEN", 1, "navigate_to_screen");
        public static final Type CUSTOM = new Type("CUSTOM", 2, "custom_event");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{OPEN_URL, NAV_TO_SCREEN, CUSTOM};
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
