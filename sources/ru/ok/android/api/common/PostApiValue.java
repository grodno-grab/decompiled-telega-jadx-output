package ru.ok.android.api.common;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiParam;

/* JADX INFO: compiled from: PostApiValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PostApiValue extends StringishApiValue {
    @Override // ru.ok.android.api.common.BoxedApiValue
    public boolean shouldPost() {
        return true;
    }

    public PostApiValue(String str) {
        super(str);
    }

    @Override // ru.ok.android.api.common.BoxedApiValue
    public ApiParam intoParam(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PostApiParam(name, (String) getValue());
    }
}
