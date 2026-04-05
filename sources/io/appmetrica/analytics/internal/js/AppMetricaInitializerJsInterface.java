package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0581t1;

/* JADX INFO: loaded from: classes4.dex */
public class AppMetricaInitializerJsInterface {
    private final C0581t1 a;

    public AppMetricaInitializerJsInterface(C0581t1 c0581t1) {
        this.a = c0581t1;
    }

    @JavascriptInterface
    public void init(String str) {
        this.a.c(str);
    }
}
