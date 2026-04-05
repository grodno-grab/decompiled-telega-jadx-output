package ru.dahl.messenger.data.rest;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiResult<T> {
    private final T data;
    private final String message;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResult copy$default(ApiResult apiResult, Object obj, String str, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = apiResult.data;
        }
        if ((i & 2) != 0) {
            str = apiResult.message;
        }
        if ((i & 4) != 0) {
            z = apiResult.success;
        }
        return apiResult.copy(obj, str, z);
    }

    public final T component1() {
        return this.data;
    }

    public final String component2() {
        return this.message;
    }

    public final boolean component3() {
        return this.success;
    }

    public final ApiResult<T> copy(T t, String str, boolean z) {
        return new ApiResult<>(t, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiResult)) {
            return false;
        }
        ApiResult apiResult = (ApiResult) obj;
        return Intrinsics.areEqual(this.data, apiResult.data) && Intrinsics.areEqual(this.message, apiResult.message) && this.success == apiResult.success;
    }

    public int hashCode() {
        T t = this.data;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.success);
    }

    public String toString() {
        return "ApiResult(data=" + this.data + ", message=" + this.message + ", success=" + this.success + ")";
    }

    public ApiResult(T t, String str, boolean z) {
        this.data = t;
        this.message = str;
        this.success = z;
    }

    public /* synthetic */ ApiResult(Object obj, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, (i & 4) != 0 ? true : z);
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.success;
    }
}
