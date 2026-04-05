package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.calls.DahlCallRepositoryKt;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoButton {

    @SerializedName("on_click")
    private final OnClick onClick;

    @SerializedName("title")
    private final String title;

    @SerializedName(Tracker.InviteAnalyticsConstants.PARAM_TYPE)
    private final Type type;

    public static /* synthetic */ PromoButton copy$default(PromoButton promoButton, String str, Type type, OnClick onClick, int i, Object obj) {
        if ((i & 1) != 0) {
            str = promoButton.title;
        }
        if ((i & 2) != 0) {
            type = promoButton.type;
        }
        if ((i & 4) != 0) {
            onClick = promoButton.onClick;
        }
        return promoButton.copy(str, type, onClick);
    }

    public final String component1() {
        return this.title;
    }

    public final Type component2() {
        return this.type;
    }

    public final OnClick component3() {
        return this.onClick;
    }

    public final PromoButton copy(String title, Type type, OnClick onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PromoButton(title, type, onClick);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromoButton)) {
            return false;
        }
        PromoButton promoButton = (PromoButton) obj;
        return Intrinsics.areEqual(this.title, promoButton.title) && this.type == promoButton.type && Intrinsics.areEqual(this.onClick, promoButton.onClick);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.type.hashCode()) * 31;
        OnClick onClick = this.onClick;
        return iHashCode + (onClick == null ? 0 : onClick.hashCode());
    }

    public String toString() {
        return "PromoButton(title=" + this.title + ", type=" + this.type + ", onClick=" + this.onClick + ")";
    }

    public PromoButton(String title, Type type, OnClick onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.type = type;
        this.onClick = onClick;
    }

    public /* synthetic */ PromoButton(String str, Type type, OnClick onClick, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, type, (i & 4) != 0 ? null : onClick);
    }

    public final String getTitle() {
        return this.title;
    }

    public final Type getType() {
        return this.type;
    }

    public final OnClick getOnClick() {
        return this.onClick;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String value;
        public static final Type LINK = new Type("LINK", 0, DahlCallRepositoryKt.QUERY_JOIN_LINK);
        public static final Type ROUND_FILLED = new Type("ROUND_FILLED", 1, "round_filled");
        public static final Type ROUND_FILLED_GRAY = new Type("ROUND_FILLED_GRAY", 2, "round_filled_gray");
        public static final Type NONE = new Type("NONE", 3, "none");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{LINK, ROUND_FILLED, ROUND_FILLED_GRAY, NONE};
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
