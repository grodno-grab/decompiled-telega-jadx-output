package ru.dahl.messenger.data.rest;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: ApiError.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ErrorResponse {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;
    private final String error;
    private final String message;
    private final boolean success;

    public ErrorResponse() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, boolean z, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = errorResponse.success;
        }
        if ((i & 2) != 0) {
            str = errorResponse.message;
        }
        if ((i & 4) != 0) {
            str2 = errorResponse.error;
        }
        if ((i & 8) != 0) {
            str3 = errorResponse.callId;
        }
        return errorResponse.copy(z, str, str2, str3);
    }

    public final boolean component1() {
        return this.success;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.error;
    }

    public final String component4() {
        return this.callId;
    }

    public final ErrorResponse copy(boolean z, String str, String str2, String str3) {
        return new ErrorResponse(z, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResponse)) {
            return false;
        }
        ErrorResponse errorResponse = (ErrorResponse) obj;
        return this.success == errorResponse.success && Intrinsics.areEqual(this.message, errorResponse.message) && Intrinsics.areEqual(this.error, errorResponse.error) && Intrinsics.areEqual(this.callId, errorResponse.callId);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.error;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.callId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ErrorResponse(success=" + this.success + ", message=" + this.message + ", error=" + this.error + ", callId=" + this.callId + ")";
    }

    public ErrorResponse(boolean z, String str, String str2, String str3) {
        this.success = z;
        this.message = str;
        this.error = str2;
        this.callId = str3;
    }

    public /* synthetic */ ErrorResponse(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getError() {
        return this.error;
    }

    public final String getCallId() {
        return this.callId;
    }
}
