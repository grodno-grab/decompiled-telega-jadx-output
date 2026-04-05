package ru.dahl.messenger.waitlist;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import j$.time.Instant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Token {

    @SerializedName("challenge")
    private final String challenge;

    @SerializedName("platform")
    private final String platform;

    @SerializedName("timestamp")
    private final long timestamp;

    @SerializedName("encrypted_token")
    private final String token;

    @SerializedName("token_type")
    private final String type;

    public Token(String token, String challenge, String type, String platform, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.token = token;
        this.challenge = challenge;
        this.type = type;
        this.platform = platform;
        this.timestamp = j;
    }

    public static /* synthetic */ Token copy$default(Token token, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = token.token;
        }
        if ((i & 2) != 0) {
            str2 = token.challenge;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = token.type;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = token.platform;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            j = token.timestamp;
        }
        return token.copy(str, str5, str6, str7, j);
    }

    public final String component1() {
        return this.token;
    }

    public final String component2() {
        return this.challenge;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.platform;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final Token copy(String token, String challenge, String type, String platform, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new Token(token, challenge, type, platform, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return Intrinsics.areEqual(this.token, token.token) && Intrinsics.areEqual(this.challenge, token.challenge) && Intrinsics.areEqual(this.type, token.type) && Intrinsics.areEqual(this.platform, token.platform) && this.timestamp == token.timestamp;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + ((this.platform.hashCode() + ((this.type.hashCode() + ((this.challenge.hashCode() + (this.token.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "Token(token=" + this.token + ", challenge=" + this.challenge + ", type=" + this.type + ", platform=" + this.platform + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ Token(String str, String str2, String str3, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? ConstantDeviceInfo.APP_PLATFORM : str4, (i & 16) != 0 ? Instant.now().getEpochSecond() : j);
    }
}
