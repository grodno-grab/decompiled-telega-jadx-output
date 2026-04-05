package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallEndRequestBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallEndRequestBody {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    public static /* synthetic */ CallEndRequestBody copy$default(CallEndRequestBody callEndRequestBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callEndRequestBody.callId;
        }
        return callEndRequestBody.copy(str);
    }

    public final String component1() {
        return this.callId;
    }

    public final CallEndRequestBody copy(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return new CallEndRequestBody(callId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CallEndRequestBody) && Intrinsics.areEqual(this.callId, ((CallEndRequestBody) obj).callId);
    }

    public int hashCode() {
        return this.callId.hashCode();
    }

    public String toString() {
        return "CallEndRequestBody(callId=" + this.callId + ")";
    }

    public CallEndRequestBody(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.callId = callId;
    }

    public final String getCallId() {
        return this.callId;
    }
}
