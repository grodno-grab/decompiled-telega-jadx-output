package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TokenResponse {

    @SerializedName("access_token")
    private final String accessToken;

    @SerializedName("expiration")
    private final Instant expiresAt;

    /* JADX WARN: Multi-variable type inference failed */
    public TokenResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TokenResponse copy$default(TokenResponse tokenResponse, String str, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenResponse.accessToken;
        }
        if ((i & 2) != 0) {
            instant = tokenResponse.expiresAt;
        }
        return tokenResponse.copy(str, instant);
    }

    public final String component1() {
        return this.accessToken;
    }

    public final Instant component2() {
        return this.expiresAt;
    }

    public final TokenResponse copy(String str, Instant instant) {
        return new TokenResponse(str, instant);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenResponse)) {
            return false;
        }
        TokenResponse tokenResponse = (TokenResponse) obj;
        return Intrinsics.areEqual(this.accessToken, tokenResponse.accessToken) && Intrinsics.areEqual(this.expiresAt, tokenResponse.expiresAt);
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Instant instant = this.expiresAt;
        return iHashCode + (instant != null ? instant.hashCode() : 0);
    }

    public String toString() {
        return "TokenResponse(accessToken=" + this.accessToken + ", expiresAt=" + this.expiresAt + ")";
    }

    public TokenResponse(String str, Instant instant) {
        this.accessToken = str;
        this.expiresAt = instant;
    }

    public /* synthetic */ TokenResponse(String str, Instant instant, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : instant);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }
}
