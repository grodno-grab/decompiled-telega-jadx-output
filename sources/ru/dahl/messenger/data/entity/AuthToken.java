package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthToken.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AuthToken {

    @SerializedName("access_token")
    private final String accessToken;

    @SerializedName("expiration")
    private final Instant expiresAt;

    @SerializedName("refresh_token")
    private final String refreshToken;

    public static /* synthetic */ AuthToken copy$default(AuthToken authToken, String str, String str2, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authToken.refreshToken;
        }
        if ((i & 2) != 0) {
            str2 = authToken.accessToken;
        }
        if ((i & 4) != 0) {
            instant = authToken.expiresAt;
        }
        return authToken.copy(str, str2, instant);
    }

    public final String component1() {
        return this.refreshToken;
    }

    public final String component2() {
        return this.accessToken;
    }

    public final Instant component3() {
        return this.expiresAt;
    }

    public final AuthToken copy(String str, String str2, Instant instant) {
        return new AuthToken(str, str2, instant);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthToken)) {
            return false;
        }
        AuthToken authToken = (AuthToken) obj;
        return Intrinsics.areEqual(this.refreshToken, authToken.refreshToken) && Intrinsics.areEqual(this.accessToken, authToken.accessToken) && Intrinsics.areEqual(this.expiresAt, authToken.expiresAt);
    }

    public int hashCode() {
        String str = this.refreshToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Instant instant = this.expiresAt;
        return iHashCode2 + (instant != null ? instant.hashCode() : 0);
    }

    public String toString() {
        return "AuthToken(refreshToken=" + this.refreshToken + ", accessToken=" + this.accessToken + ", expiresAt=" + this.expiresAt + ")";
    }

    public AuthToken(String str, String str2, Instant instant) {
        this.refreshToken = str;
        this.accessToken = str2;
        this.expiresAt = instant;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }
}
