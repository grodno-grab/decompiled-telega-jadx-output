package ru.dahl.messenger.data.entity;

import android.os.Build;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: AuthUser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AuthUser {

    @SerializedName("app_version")
    private final String appVersion;
    private final transient String authKeyId;

    @SerializedName("dc_version")
    private final int dcVersion;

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

    @SerializedName("phone")
    private final String phone;

    @SerializedName("platform")
    private final String platform;

    @SerializedName("system_version")
    private final String systemVersion;

    @SerializedName("timezone")
    private final String timezone;

    @SerializedName("username")
    private final String username;

    public final String component1() {
        return this.username;
    }

    public final String component10() {
        return this.deviceModel;
    }

    public final String component11() {
        return this.systemVersion;
    }

    public final int component12() {
        return this.dcVersion;
    }

    public final String component13() {
        return this.authKeyId;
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

    public final String component5() {
        return this.appVersion;
    }

    public final String component6() {
        return this.language;
    }

    public final String component7() {
        return this.timezone;
    }

    public final String component8() {
        return this.ip;
    }

    public final String component9() {
        return this.platform;
    }

    public final AuthUser copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String platform, String deviceModel, String systemVersion, int i, String authKeyId) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(systemVersion, "systemVersion");
        Intrinsics.checkNotNullParameter(authKeyId, "authKeyId");
        return new AuthUser(str, str2, str3, str4, str5, str6, str7, str8, platform, deviceModel, systemVersion, i, authKeyId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthUser)) {
            return false;
        }
        AuthUser authUser = (AuthUser) obj;
        return Intrinsics.areEqual(this.username, authUser.username) && Intrinsics.areEqual(this.firstName, authUser.firstName) && Intrinsics.areEqual(this.lastName, authUser.lastName) && Intrinsics.areEqual(this.phone, authUser.phone) && Intrinsics.areEqual(this.appVersion, authUser.appVersion) && Intrinsics.areEqual(this.language, authUser.language) && Intrinsics.areEqual(this.timezone, authUser.timezone) && Intrinsics.areEqual(this.ip, authUser.ip) && Intrinsics.areEqual(this.platform, authUser.platform) && Intrinsics.areEqual(this.deviceModel, authUser.deviceModel) && Intrinsics.areEqual(this.systemVersion, authUser.systemVersion) && this.dcVersion == authUser.dcVersion && Intrinsics.areEqual(this.authKeyId, authUser.authKeyId);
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
        String str5 = this.appVersion;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.language;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.timezone;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ip;
        return ((((((((((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.platform.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.systemVersion.hashCode()) * 31) + Integer.hashCode(this.dcVersion)) * 31) + this.authKeyId.hashCode();
    }

    public String toString() {
        return "AuthUser(username=" + this.username + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ", appVersion=" + this.appVersion + ", language=" + this.language + ", timezone=" + this.timezone + ", ip=" + this.ip + ", platform=" + this.platform + ", deviceModel=" + this.deviceModel + ", systemVersion=" + this.systemVersion + ", dcVersion=" + this.dcVersion + ", authKeyId=" + this.authKeyId + ")";
    }

    public AuthUser(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String platform, String deviceModel, String systemVersion, int i, String authKeyId) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(systemVersion, "systemVersion");
        Intrinsics.checkNotNullParameter(authKeyId, "authKeyId");
        this.username = str;
        this.firstName = str2;
        this.lastName = str3;
        this.phone = str4;
        this.appVersion = str5;
        this.language = str6;
        this.timezone = str7;
        this.ip = str8;
        this.platform = platform;
        this.deviceModel = deviceModel;
        this.systemVersion = systemVersion;
        this.dcVersion = i;
        this.authKeyId = authKeyId;
    }

    public /* synthetic */ AuthUser(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String string;
        String str13 = (i2 & 128) != 0 ? "" : str8;
        String str14 = (i2 & 256) != 0 ? ConstantDeviceInfo.APP_PLATFORM : str9;
        String deviceName = (i2 & 512) != 0 ? Utils.INSTANCE.getDeviceName() : str10;
        if ((i2 & 1024) != 0) {
            int i3 = Build.VERSION.SDK_INT;
            StringBuilder sb = new StringBuilder();
            sb.append(i3);
            string = sb.toString();
        } else {
            string = str11;
        }
        this(str, str2, str3, str4, str5, str6, str7, str13, str14, deviceName, string, i, (i2 & 4096) != 0 ? "" : str12);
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

    public final String getPlatform() {
        return this.platform;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getSystemVersion() {
        return this.systemVersion;
    }

    public final int getDcVersion() {
        return this.dcVersion;
    }

    public final String getAuthKeyId() {
        return this.authKeyId;
    }
}
