package io.appmetrica.analytics.impl;

import android.os.Process;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0417mb implements InterfaceC0119al {
    @Override // io.appmetrica.analytics.impl.InterfaceC0119al
    public final boolean a(C0341jb c0341jb) {
        Integer num = c0341jb.f;
        return num == null || num.intValue() != Process.myPid();
    }
}
