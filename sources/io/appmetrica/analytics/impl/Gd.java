package io.appmetrica.analytics.impl;

import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
public final class Gd implements InterfaceC0119al {
    public final int a;

    public Gd(int i) {
        this.a = i;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0119al
    public final boolean a(String str) {
        return this.a != Process.myPid();
    }
}
