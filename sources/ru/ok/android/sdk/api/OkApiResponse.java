package ru.ok.android.sdk.api;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OkApiInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class OkApiResponse {
    private final Object response;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OkApiResponse) && Intrinsics.areEqual(this.response, ((OkApiResponse) obj).response);
    }

    public int hashCode() {
        Object obj = this.response;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "OkApiResponse(response=" + this.response + ")";
    }

    public OkApiResponse(Object obj) {
        this.response = obj;
    }

    public final Object getResponse() {
        return this.response;
    }
}
