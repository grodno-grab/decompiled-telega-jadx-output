package ru.ok.android.commons.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HttpHeader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpHeader {
    private final String name;
    private final String value;

    public HttpHeader(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean nameMatches(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.equals(this.name, name, true);
    }

    public String toString() {
        return this.name + ": " + this.value;
    }
}
