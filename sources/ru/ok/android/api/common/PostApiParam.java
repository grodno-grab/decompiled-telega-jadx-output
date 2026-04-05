package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostApiParam.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PostApiParam extends StringishApiParam {
    @Override // ru.ok.android.api.core.ApiParam
    public boolean shouldPost() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostApiParam(String name, String str) {
        super(name, str);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
