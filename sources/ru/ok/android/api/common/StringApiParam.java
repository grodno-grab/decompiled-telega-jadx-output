package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StringApiParam extends StringishApiParam {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringApiParam(String name, String str) {
        super(name, str);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
