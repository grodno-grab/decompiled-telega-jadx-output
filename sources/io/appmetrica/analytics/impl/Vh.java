package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class Vh implements Runnable {
    public final /* synthetic */ ModuleEvent a;
    public final /* synthetic */ C0271gi b;

    public Vh(C0271gi c0271gi, ModuleEvent moduleEvent) {
        this.b = c0271gi;
        this.a = moduleEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportEvent(this.a);
    }
}
