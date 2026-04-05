package com.google.crypto.tink.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
abstract class BuildDispatchedCode {
    public static Integer getApiLevel() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }
}
