package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.repository.UserRepository;

/* JADX INFO: compiled from: PushTokenData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PushTokenData {

    @SerializedName("fcm_priority")
    private final String fcmPriority;

    @SerializedName("platform")
    private final String platform;

    @SerializedName("token")
    private final String token;

    @SerializedName("token_type")
    private final String tokenType;

    public static /* synthetic */ PushTokenData copy$default(PushTokenData pushTokenData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pushTokenData.fcmPriority;
        }
        if ((i & 2) != 0) {
            str2 = pushTokenData.platform;
        }
        if ((i & 4) != 0) {
            str3 = pushTokenData.token;
        }
        if ((i & 8) != 0) {
            str4 = pushTokenData.tokenType;
        }
        return pushTokenData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.fcmPriority;
    }

    public final String component2() {
        return this.platform;
    }

    public final String component3() {
        return this.token;
    }

    public final String component4() {
        return this.tokenType;
    }

    public final PushTokenData copy(String fcmPriority, String platform, String token, String tokenType) {
        Intrinsics.checkNotNullParameter(fcmPriority, "fcmPriority");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        return new PushTokenData(fcmPriority, platform, token, tokenType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushTokenData)) {
            return false;
        }
        PushTokenData pushTokenData = (PushTokenData) obj;
        return Intrinsics.areEqual(this.fcmPriority, pushTokenData.fcmPriority) && Intrinsics.areEqual(this.platform, pushTokenData.platform) && Intrinsics.areEqual(this.token, pushTokenData.token) && Intrinsics.areEqual(this.tokenType, pushTokenData.tokenType);
    }

    public int hashCode() {
        return (((((this.fcmPriority.hashCode() * 31) + this.platform.hashCode()) * 31) + this.token.hashCode()) * 31) + this.tokenType.hashCode();
    }

    public String toString() {
        return "PushTokenData(fcmPriority=" + this.fcmPriority + ", platform=" + this.platform + ", token=" + this.token + ", tokenType=" + this.tokenType + ")";
    }

    public PushTokenData(String fcmPriority, String platform, String token, String tokenType) {
        Intrinsics.checkNotNullParameter(fcmPriority, "fcmPriority");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        this.fcmPriority = fcmPriority;
        this.platform = platform;
        this.token = token;
        this.tokenType = tokenType;
    }

    public /* synthetic */ PushTokenData(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "high" : str, (i & 2) != 0 ? ConstantDeviceInfo.APP_PLATFORM : str2, str3, (i & 8) != 0 ? UserRepository.PUSH_TYPE_FIREBASE : str4);
    }

    public final String getFcmPriority() {
        return this.fcmPriority;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenType() {
        return this.tokenType;
    }
}
