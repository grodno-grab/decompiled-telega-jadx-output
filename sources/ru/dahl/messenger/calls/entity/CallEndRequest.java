package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallEndRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallEndRequest {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    public static /* synthetic */ CallEndRequest copy$default(CallEndRequest callEndRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callEndRequest.callId;
        }
        return callEndRequest.copy(str);
    }

    public final String component1() {
        return this.callId;
    }

    public final CallEndRequest copy(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return new CallEndRequest(callId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CallEndRequest) && Intrinsics.areEqual(this.callId, ((CallEndRequest) obj).callId);
    }

    public int hashCode() {
        return this.callId.hashCode();
    }

    public String toString() {
        return "CallEndRequest(callId=" + this.callId + ")";
    }

    public CallEndRequest(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.callId = callId;
    }

    public final String getCallId() {
        return this.callId;
    }
}
