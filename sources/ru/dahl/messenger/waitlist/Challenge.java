package ru.dahl.messenger.waitlist;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Challenge {

    @SerializedName("challenge")
    private final String challenge;
    private final long timestamp;

    @SerializedName("ttl")
    private final int ttl;

    public Challenge() {
        this(null, 0, 0L, 7, null);
    }

    public static /* synthetic */ Challenge copy$default(Challenge challenge, String str, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = challenge.challenge;
        }
        if ((i2 & 2) != 0) {
            i = challenge.ttl;
        }
        if ((i2 & 4) != 0) {
            j = challenge.timestamp;
        }
        return challenge.copy(str, i, j);
    }

    public final String component1() {
        return this.challenge;
    }

    public final int component2() {
        return this.ttl;
    }

    public final long component3() {
        return this.timestamp;
    }

    public final Challenge copy(String challenge, int i, long j) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        return new Challenge(challenge, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return Intrinsics.areEqual(this.challenge, challenge.challenge) && this.ttl == challenge.ttl && this.timestamp == challenge.timestamp;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + ((Integer.hashCode(this.ttl) + (this.challenge.hashCode() * 31)) * 31);
    }

    public final boolean isExpired() {
        return Instant.now().getEpochSecond() - this.timestamp > ((long) (this.ttl + (-10)));
    }

    public String toString() {
        return "Challenge(challenge=" + this.challenge + ", ttl=" + this.ttl + ", timestamp=" + this.timestamp + ")";
    }

    public Challenge(String challenge, int i, long j) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        this.challenge = challenge;
        this.ttl = i;
        this.timestamp = j;
    }

    public /* synthetic */ Challenge(String str, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? Instant.now().getEpochSecond() : j);
    }
}
