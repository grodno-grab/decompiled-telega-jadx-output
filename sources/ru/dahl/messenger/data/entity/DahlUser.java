package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import j$.time.Instant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DahlUser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlUser {
    public static final Companion Companion = new Companion(null);
    private static final DahlUser empty = new DahlUser(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 98304, null);

    @SerializedName("app_version")
    private final String appVersion;

    @SerializedName("auth_key_id")
    private final String authKeyId;

    @SerializedName("device_model")
    private final String deviceModel;

    @SerializedName("first_name")
    private final String firstName;

    @SerializedName("ip")
    private final String ip;

    @SerializedName("language")
    private final String language;

    @SerializedName("last_name")
    private final String lastName;

    @SerializedName("last_seen_at")
    private final Instant lastSeenAt;

    @SerializedName("phone")
    private final String phone;

    @SerializedName("platform")
    private final String platform;

    @SerializedName("system_version")
    private final String systemVersion;

    @SerializedName("timezone")
    private final String timezone;

    @SerializedName("user_id")
    private final Long userId;

    @SerializedName("username")
    private final String username;

    @SerializedName(CommonUrlParts.UUID)
    private final String uuid;

    @SerializedName("verified")
    private final boolean verified;

    @SerializedName("view_mode")
    private final ViewMode viewMode;

    public final String component1() {
        return this.username;
    }

    public final String component10() {
        return this.appVersion;
    }

    public final String component11() {
        return this.language;
    }

    public final String component12() {
        return this.timezone;
    }

    public final String component13() {
        return this.ip;
    }

    public final Instant component14() {
        return this.lastSeenAt;
    }

    public final String component15() {
        return this.uuid;
    }

    public final boolean component16() {
        return this.verified;
    }

    public final ViewMode component17() {
        return this.viewMode;
    }

    public final String component2() {
        return this.firstName;
    }

    public final String component3() {
        return this.lastName;
    }

    public final String component4() {
        return this.phone;
    }

    public final Long component5() {
        return this.userId;
    }

    public final String component6() {
        return this.authKeyId;
    }

    public final String component7() {
        return this.platform;
    }

    public final String component8() {
        return this.deviceModel;
    }

    public final String component9() {
        return this.systemVersion;
    }

    public final DahlUser copy(String str, String str2, String str3, String str4, Long l, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Instant instant, String str13, boolean z, ViewMode viewMode) {
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        return new DahlUser(str, str2, str3, str4, l, str5, str6, str7, str8, str9, str10, str11, str12, instant, str13, z, viewMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DahlUser)) {
            return false;
        }
        DahlUser dahlUser = (DahlUser) obj;
        return Intrinsics.areEqual(this.username, dahlUser.username) && Intrinsics.areEqual(this.firstName, dahlUser.firstName) && Intrinsics.areEqual(this.lastName, dahlUser.lastName) && Intrinsics.areEqual(this.phone, dahlUser.phone) && Intrinsics.areEqual(this.userId, dahlUser.userId) && Intrinsics.areEqual(this.authKeyId, dahlUser.authKeyId) && Intrinsics.areEqual(this.platform, dahlUser.platform) && Intrinsics.areEqual(this.deviceModel, dahlUser.deviceModel) && Intrinsics.areEqual(this.systemVersion, dahlUser.systemVersion) && Intrinsics.areEqual(this.appVersion, dahlUser.appVersion) && Intrinsics.areEqual(this.language, dahlUser.language) && Intrinsics.areEqual(this.timezone, dahlUser.timezone) && Intrinsics.areEqual(this.ip, dahlUser.ip) && Intrinsics.areEqual(this.lastSeenAt, dahlUser.lastSeenAt) && Intrinsics.areEqual(this.uuid, dahlUser.uuid) && this.verified == dahlUser.verified && this.viewMode == dahlUser.viewMode;
    }

    public int hashCode() {
        String str = this.username;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.phone;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.userId;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.authKeyId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.platform;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceModel;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.systemVersion;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.appVersion;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.language;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.timezone;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.ip;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Instant instant = this.lastSeenAt;
        int iHashCode14 = (iHashCode13 + (instant == null ? 0 : instant.hashCode())) * 31;
        String str13 = this.uuid;
        return ((((iHashCode14 + (str13 != null ? str13.hashCode() : 0)) * 31) + Boolean.hashCode(this.verified)) * 31) + this.viewMode.hashCode();
    }

    public String toString() {
        return "DahlUser(username=" + this.username + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ", userId=" + this.userId + ", authKeyId=" + this.authKeyId + ", platform=" + this.platform + ", deviceModel=" + this.deviceModel + ", systemVersion=" + this.systemVersion + ", appVersion=" + this.appVersion + ", language=" + this.language + ", timezone=" + this.timezone + ", ip=" + this.ip + ", lastSeenAt=" + this.lastSeenAt + ", uuid=" + this.uuid + ", verified=" + this.verified + ", viewMode=" + this.viewMode + ")";
    }

    public DahlUser(String str, String str2, String str3, String str4, Long l, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Instant instant, String str13, boolean z, ViewMode viewMode) {
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        this.username = str;
        this.firstName = str2;
        this.lastName = str3;
        this.phone = str4;
        this.userId = l;
        this.authKeyId = str5;
        this.platform = str6;
        this.deviceModel = str7;
        this.systemVersion = str8;
        this.appVersion = str9;
        this.language = str10;
        this.timezone = str11;
        this.ip = str12;
        this.lastSeenAt = instant;
        this.uuid = str13;
        this.verified = z;
        this.viewMode = viewMode;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getAuthKeyId() {
        return this.authKeyId;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getSystemVersion() {
        return this.systemVersion;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getIp() {
        return this.ip;
    }

    public final Instant getLastSeenAt() {
        return this.lastSeenAt;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public final ViewMode getViewMode() {
        return this.viewMode;
    }

    public /* synthetic */ DahlUser(String str, String str2, String str3, String str4, Long l, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Instant instant, String str13, boolean z, ViewMode viewMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, l, str5, str6, str7, str8, str9, str10, str11, str12, instant, str13, (i & 32768) != 0 ? false : z, (i & 65536) != 0 ? ViewMode.DEFAULT : viewMode);
    }

    /* JADX INFO: compiled from: DahlUser.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DahlUser getEmpty() {
            return DahlUser.empty;
        }
    }
}
