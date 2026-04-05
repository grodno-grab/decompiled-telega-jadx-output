package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallResponse {

    @SerializedName("anonym_token")
    private final String anonymToken;

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    @SerializedName("join_link")
    private final String joinLink;

    public static /* synthetic */ CallResponse copy$default(CallResponse callResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callResponse.callId;
        }
        if ((i & 2) != 0) {
            str2 = callResponse.joinLink;
        }
        if ((i & 4) != 0) {
            str3 = callResponse.anonymToken;
        }
        return callResponse.copy(str, str2, str3);
    }

    public final String component1() {
        return this.callId;
    }

    public final String component2() {
        return this.joinLink;
    }

    public final String component3() {
        return this.anonymToken;
    }

    public final CallResponse copy(String callId, String joinLink, String anonymToken) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(anonymToken, "anonymToken");
        return new CallResponse(callId, joinLink, anonymToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallResponse)) {
            return false;
        }
        CallResponse callResponse = (CallResponse) obj;
        return Intrinsics.areEqual(this.callId, callResponse.callId) && Intrinsics.areEqual(this.joinLink, callResponse.joinLink) && Intrinsics.areEqual(this.anonymToken, callResponse.anonymToken);
    }

    public int hashCode() {
        return (((this.callId.hashCode() * 31) + this.joinLink.hashCode()) * 31) + this.anonymToken.hashCode();
    }

    public String toString() {
        return "CallResponse(callId=" + this.callId + ", joinLink=" + this.joinLink + ", anonymToken=" + this.anonymToken + ")";
    }

    public CallResponse(String callId, String joinLink, String anonymToken) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(anonymToken, "anonymToken");
        this.callId = callId;
        this.joinLink = joinLink;
        this.anonymToken = anonymToken;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final String getJoinLink() {
        return this.joinLink;
    }

    public final String getAnonymToken() {
        return this.anonymToken;
    }
}
