package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallParticipant {

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("user_id")
    private final long userId;

    public static /* synthetic */ CallParticipant copy$default(CallParticipant callParticipant, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = callParticipant.userId;
        }
        if ((i & 2) != 0) {
            str = callParticipant.displayName;
        }
        return callParticipant.copy(j, str);
    }

    public final long component1() {
        return this.userId;
    }

    public final String component2() {
        return this.displayName;
    }

    public final CallParticipant copy(long j, String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new CallParticipant(j, displayName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallParticipant)) {
            return false;
        }
        CallParticipant callParticipant = (CallParticipant) obj;
        return this.userId == callParticipant.userId && Intrinsics.areEqual(this.displayName, callParticipant.displayName);
    }

    public int hashCode() {
        return (Long.hashCode(this.userId) * 31) + this.displayName.hashCode();
    }

    public String toString() {
        return "CallParticipant(userId=" + this.userId + ", displayName=" + this.displayName + ")";
    }

    public CallParticipant(long j, String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.userId = j;
        this.displayName = displayName;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }
}
