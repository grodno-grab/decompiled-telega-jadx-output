package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Image {

    @SerializedName("content_link")
    private final String contentLink;

    @SerializedName("content_name")
    private final String contentName;

    @SerializedName(Tracker.InviteAnalyticsConstants.PARAM_TYPE)
    private final Type type;

    public static /* synthetic */ Image copy$default(Image image, Type type, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            type = image.type;
        }
        if ((i & 2) != 0) {
            str = image.contentName;
        }
        if ((i & 4) != 0) {
            str2 = image.contentLink;
        }
        return image.copy(type, str, str2);
    }

    public final Type component1() {
        return this.type;
    }

    public final String component2() {
        return this.contentName;
    }

    public final String component3() {
        return this.contentLink;
    }

    public final Image copy(Type type, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Image(type, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        return this.type == image.type && Intrinsics.areEqual(this.contentName, image.contentName) && Intrinsics.areEqual(this.contentLink, image.contentLink);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.contentName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentLink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Image(type=" + this.type + ", contentName=" + this.contentName + ", contentLink=" + this.contentLink + ")";
    }

    public Image(Type type, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.contentName = str;
        this.contentLink = str2;
    }

    public /* synthetic */ Image(Type type, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final Type getType() {
        return this.type;
    }

    public final String getContentName() {
        return this.contentName;
    }

    public final String getContentLink() {
        return this.contentLink;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final String value;
        public static final Type ICON = new Type("ICON", 0, "icon");
        public static final Type MARKER = new Type("MARKER", 1, "marker");
        public static final Type ILLUSTRATION_SQUARE = new Type("ILLUSTRATION_SQUARE", 2, "illustration_square");
        public static final Type ILLUSTRATION = new Type("ILLUSTRATION", 3, "illustration");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{ICON, MARKER, ILLUSTRATION_SQUARE, ILLUSTRATION};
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
