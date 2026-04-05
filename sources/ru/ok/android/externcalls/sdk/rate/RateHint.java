package ru.ok.android.externcalls.sdk.rate;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RateHint.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateHint {
    private final String reason;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RateHint) && Intrinsics.areEqual(this.reason, ((RateHint) obj).reason);
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    public String toString() {
        return "RateHint(reason=" + this.reason + ")";
    }

    public RateHint(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final String getReason() {
        return this.reason;
    }
}
