package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: JoinCallBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinCallBody {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    public static /* synthetic */ JoinCallBody copy$default(JoinCallBody joinCallBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joinCallBody.callId;
        }
        return joinCallBody.copy(str);
    }

    public final String component1() {
        return this.callId;
    }

    public final JoinCallBody copy(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        return new JoinCallBody(callId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JoinCallBody) && Intrinsics.areEqual(this.callId, ((JoinCallBody) obj).callId);
    }

    public int hashCode() {
        return this.callId.hashCode();
    }

    public String toString() {
        return "JoinCallBody(callId=" + this.callId + ")";
    }

    public JoinCallBody(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.callId = callId;
    }

    public final String getCallId() {
        return this.callId;
    }
}
