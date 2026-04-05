package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CallToken.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallToken {

    @SerializedName("expires_at")
    private final Instant expiresAt;

    @SerializedName("token")
    private final String token;

    /* JADX WARN: Multi-variable type inference failed */
    public CallToken() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CallToken copy$default(CallToken callToken, String str, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callToken.token;
        }
        if ((i & 2) != 0) {
            instant = callToken.expiresAt;
        }
        return callToken.copy(str, instant);
    }

    public final String component1() {
        return this.token;
    }

    public final Instant component2() {
        return this.expiresAt;
    }

    public final CallToken copy(String token, Instant expiresAt) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        return new CallToken(token, expiresAt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallToken)) {
            return false;
        }
        CallToken callToken = (CallToken) obj;
        return Intrinsics.areEqual(this.token, callToken.token) && Intrinsics.areEqual(this.expiresAt, callToken.expiresAt);
    }

    public int hashCode() {
        return (this.token.hashCode() * 31) + this.expiresAt.hashCode();
    }

    public String toString() {
        return "CallToken(token=" + this.token + ", expiresAt=" + this.expiresAt + ")";
    }

    public CallToken(String token, Instant expiresAt) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        this.token = token;
        this.expiresAt = expiresAt;
    }

    public final String getToken() {
        return this.token;
    }

    public /* synthetic */ CallToken(String str, Instant instant, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? Instant.MIN : instant);
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final boolean isExpired() {
        return StringsKt.isBlank(this.token) || Instant.now().isAfter(this.expiresAt);
    }
}
