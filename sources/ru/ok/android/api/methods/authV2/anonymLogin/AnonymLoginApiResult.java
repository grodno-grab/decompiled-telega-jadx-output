package ru.ok.android.api.methods.authV2.anonymLogin;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnonymLoginApiResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AnonymLoginApiResult {
    private final String sessionKey;
    private final String sessionSecret;

    public AnonymLoginApiResult(String sessionKey, String sessionSecret) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(sessionSecret, "sessionSecret");
        this.sessionKey = sessionKey;
        this.sessionSecret = sessionSecret;
    }

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final String getSessionSecret() {
        return this.sessionSecret;
    }
}
