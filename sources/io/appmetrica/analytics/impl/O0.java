package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class O0 implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ C0581t1 b;

    public O0(C0581t1 c0581t1, Intent intent) {
        this.b = c0581t1;
        this.a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0712y7 c0712y7 = this.b.d().b;
        Intent intent = this.a;
        c0712y7.getClass();
        if (intent != null) {
            c0712y7.a(intent.getDataString(), false);
        }
    }
}
