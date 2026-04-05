package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0581t1;

/* JADX INFO: loaded from: classes4.dex */
public class AppMetricaJsInterface {
    private final C0581t1 a;

    public AppMetricaJsInterface(C0581t1 c0581t1) {
        this.a = c0581t1;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.a.d(str, str2);
    }
}
