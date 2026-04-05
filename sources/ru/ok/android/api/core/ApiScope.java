package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ApiScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public enum ApiScope {
    NONE,
    APPLICATION,
    OPT_SESSION,
    SESSION;

    public final ApiScope requireAtLeast(ApiScope other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (ApiScope) RangesKt.coerceAtLeast(this, other);
    }
}
