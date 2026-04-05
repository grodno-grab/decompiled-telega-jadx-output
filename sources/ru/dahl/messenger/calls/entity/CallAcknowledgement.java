package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.calls.enums.CallAckReason;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallAcknowledgement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallAcknowledgement {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    @SerializedName("reason")
    private final CallAckReason reason;

    public static /* synthetic */ CallAcknowledgement copy$default(CallAcknowledgement callAcknowledgement, String str, CallAckReason callAckReason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callAcknowledgement.callId;
        }
        if ((i & 2) != 0) {
            callAckReason = callAcknowledgement.reason;
        }
        return callAcknowledgement.copy(str, callAckReason);
    }

    public final String component1() {
        return this.callId;
    }

    public final CallAckReason component2() {
        return this.reason;
    }

    public final CallAcknowledgement copy(String callId, CallAckReason reason) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new CallAcknowledgement(callId, reason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallAcknowledgement)) {
            return false;
        }
        CallAcknowledgement callAcknowledgement = (CallAcknowledgement) obj;
        return Intrinsics.areEqual(this.callId, callAcknowledgement.callId) && this.reason == callAcknowledgement.reason;
    }

    public int hashCode() {
        return (this.callId.hashCode() * 31) + this.reason.hashCode();
    }

    public String toString() {
        return "CallAcknowledgement(callId=" + this.callId + ", reason=" + this.reason + ")";
    }

    public CallAcknowledgement(String callId, CallAckReason reason) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.callId = callId;
        this.reason = reason;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final CallAckReason getReason() {
        return this.reason;
    }
}
