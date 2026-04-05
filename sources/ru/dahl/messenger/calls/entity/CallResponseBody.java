package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallResponseBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallResponseBody {

    @SerializedName("anonym_token")
    private final String anonymToken;

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    @SerializedName("is_existing")
    private final boolean isExisting;

    @SerializedName("join_link")
    private final String joinLink;

    @SerializedName("need_reset")
    private final boolean needReset;

    public static /* synthetic */ CallResponseBody copy$default(CallResponseBody callResponseBody, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callResponseBody.callId;
        }
        if ((i & 2) != 0) {
            str2 = callResponseBody.joinLink;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = callResponseBody.anonymToken;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = callResponseBody.needReset;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = callResponseBody.isExisting;
        }
        return callResponseBody.copy(str, str4, str5, z3, z2);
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

    public final boolean component4() {
        return this.needReset;
    }

    public final boolean component5() {
        return this.isExisting;
    }

    public final CallResponseBody copy(String callId, String joinLink, String anonymToken, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(anonymToken, "anonymToken");
        return new CallResponseBody(callId, joinLink, anonymToken, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallResponseBody)) {
            return false;
        }
        CallResponseBody callResponseBody = (CallResponseBody) obj;
        return Intrinsics.areEqual(this.callId, callResponseBody.callId) && Intrinsics.areEqual(this.joinLink, callResponseBody.joinLink) && Intrinsics.areEqual(this.anonymToken, callResponseBody.anonymToken) && this.needReset == callResponseBody.needReset && this.isExisting == callResponseBody.isExisting;
    }

    public int hashCode() {
        return (((((((this.callId.hashCode() * 31) + this.joinLink.hashCode()) * 31) + this.anonymToken.hashCode()) * 31) + Boolean.hashCode(this.needReset)) * 31) + Boolean.hashCode(this.isExisting);
    }

    public String toString() {
        return "CallResponseBody(callId=" + this.callId + ", joinLink=" + this.joinLink + ", anonymToken=" + this.anonymToken + ", needReset=" + this.needReset + ", isExisting=" + this.isExisting + ")";
    }

    public CallResponseBody(String callId, String joinLink, String anonymToken, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(anonymToken, "anonymToken");
        this.callId = callId;
        this.joinLink = joinLink;
        this.anonymToken = anonymToken;
        this.needReset = z;
        this.isExisting = z2;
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

    public final boolean getNeedReset() {
        return this.needReset;
    }

    public final boolean isExisting() {
        return this.isExisting;
    }
}
