package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AuthRequest {

    @SerializedName("auth_key_id")
    private final String authKeyId;

    @SerializedName("user_id")
    private final long userId;

    public static /* synthetic */ AuthRequest copy$default(AuthRequest authRequest, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authRequest.authKeyId;
        }
        if ((i & 2) != 0) {
            j = authRequest.userId;
        }
        return authRequest.copy(str, j);
    }

    public final String component1() {
        return this.authKeyId;
    }

    public final long component2() {
        return this.userId;
    }

    public final AuthRequest copy(String authKeyId, long j) {
        Intrinsics.checkNotNullParameter(authKeyId, "authKeyId");
        return new AuthRequest(authKeyId, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthRequest)) {
            return false;
        }
        AuthRequest authRequest = (AuthRequest) obj;
        return Intrinsics.areEqual(this.authKeyId, authRequest.authKeyId) && this.userId == authRequest.userId;
    }

    public int hashCode() {
        return (this.authKeyId.hashCode() * 31) + Long.hashCode(this.userId);
    }

    public String toString() {
        return "AuthRequest(authKeyId=" + this.authKeyId + ", userId=" + this.userId + ")";
    }

    public AuthRequest(String authKeyId, long j) {
        Intrinsics.checkNotNullParameter(authKeyId, "authKeyId");
        this.authKeyId = authKeyId;
        this.userId = j;
    }

    public final String getAuthKeyId() {
        return this.authKeyId;
    }

    public final long getUserId() {
        return this.userId;
    }
}
