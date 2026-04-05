package ru.ok.android.api.core;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ApiLoginException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiLoginException extends ApiInvocationException {
    public static final Companion Companion = new Companion(null);

    public ApiLoginException(String str, String str2, String str3, String str4, String str5) {
        super(401, str, str2, str3, str4, str5, null, 64, null);
    }

    /* JADX INFO: compiled from: ApiLoginException.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
