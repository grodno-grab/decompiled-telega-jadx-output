package ru.dahl.messenger.data.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TokenRequest {
    private final String token;

    public static /* synthetic */ TokenRequest copy$default(TokenRequest tokenRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tokenRequest.token;
        }
        return tokenRequest.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final TokenRequest copy(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new TokenRequest(token);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TokenRequest) && Intrinsics.areEqual(this.token, ((TokenRequest) obj).token);
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return "TokenRequest(token=" + this.token + ")";
    }

    public TokenRequest(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
    }

    public final String getToken() {
        return this.token;
    }
}
