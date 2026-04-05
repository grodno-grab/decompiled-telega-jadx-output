package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: JoinCall.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinCall {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    public static /* synthetic */ JoinCall copy$default(JoinCall joinCall, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joinCall.callId;
        }
        return joinCall.copy(str);
    }

    public final String component1() {
        return this.callId;
    }

    public final JoinCall copy(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return new JoinCall(callId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JoinCall) && Intrinsics.areEqual(this.callId, ((JoinCall) obj).callId);
    }

    public int hashCode() {
        return this.callId.hashCode();
    }

    public String toString() {
        return "JoinCall(callId=" + this.callId + ")";
    }

    public JoinCall(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.callId = callId;
    }

    public final String getCallId() {
        return this.callId;
    }
}
