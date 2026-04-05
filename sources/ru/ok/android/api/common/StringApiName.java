package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringApiName.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StringApiName extends BoxedApiName {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringApiName(String canonicalName) {
        super(canonicalName);
        Intrinsics.checkNotNullParameter(canonicalName, "canonicalName");
    }
}
