package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParentalControlListObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParentalControlListObject {
    public static final Companion Companion = new Companion(null);
    public static final String TYPE_BOT = "bot";
    public static final String TYPE_CHANNEL = "channel";
    public static final String TYPE_CHAT = "chat";
    public static final String TYPE_USER = "user";

    @SerializedName("avatar_url")
    private final String avatar;
    private final String description;

    @SerializedName("extra_info")
    private final ExtraInfo extraInfo;

    @SerializedName("value")
    private final Long id;
    private final String link;
    private final String title;
    private final String type;

    public static /* synthetic */ ParentalControlListObject copy$default(ParentalControlListObject parentalControlListObject, Long l, String str, String str2, String str3, String str4, String str5, ExtraInfo extraInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            l = parentalControlListObject.id;
        }
        if ((i & 2) != 0) {
            str = parentalControlListObject.type;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = parentalControlListObject.title;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = parentalControlListObject.description;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = parentalControlListObject.link;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = parentalControlListObject.avatar;
        }
        String str10 = str5;
        if ((i & 64) != 0) {
            extraInfo = parentalControlListObject.extraInfo;
        }
        return parentalControlListObject.copy(l, str6, str7, str8, str9, str10, extraInfo);
    }

    public final Long component1() {
        return this.id;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.description;
    }

    public final String component5() {
        return this.link;
    }

    public final String component6() {
        return this.avatar;
    }

    public final ExtraInfo component7() {
        return this.extraInfo;
    }

    public final ParentalControlListObject copy(Long l, String str, String str2, String str3, String str4, String str5, ExtraInfo extraInfo) {
        return new ParentalControlListObject(l, str, str2, str3, str4, str5, extraInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentalControlListObject)) {
            return false;
        }
        ParentalControlListObject parentalControlListObject = (ParentalControlListObject) obj;
        return Intrinsics.areEqual(this.id, parentalControlListObject.id) && Intrinsics.areEqual(this.type, parentalControlListObject.type) && Intrinsics.areEqual(this.title, parentalControlListObject.title) && Intrinsics.areEqual(this.description, parentalControlListObject.description) && Intrinsics.areEqual(this.link, parentalControlListObject.link) && Intrinsics.areEqual(this.avatar, parentalControlListObject.avatar) && Intrinsics.areEqual(this.extraInfo, parentalControlListObject.extraInfo);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.link;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.avatar;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ExtraInfo extraInfo = this.extraInfo;
        return iHashCode6 + (extraInfo != null ? extraInfo.hashCode() : 0);
    }

    public String toString() {
        return "ParentalControlListObject(id=" + this.id + ", type=" + this.type + ", title=" + this.title + ", description=" + this.description + ", link=" + this.link + ", avatar=" + this.avatar + ", extraInfo=" + this.extraInfo + ")";
    }

    public ParentalControlListObject(Long l, String str, String str2, String str3, String str4, String str5, ExtraInfo extraInfo) {
        this.id = l;
        this.type = str;
        this.title = str2;
        this.description = str3;
        this.link = str4;
        this.avatar = str5;
        this.extraInfo = extraInfo;
    }

    public /* synthetic */ ParentalControlListObject(Long l, String str, String str2, String str3, String str4, String str5, ExtraInfo extraInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, str, str2, str3, str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : extraInfo);
    }

    public final Long getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    /* JADX INFO: compiled from: ParentalControlListObject.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
