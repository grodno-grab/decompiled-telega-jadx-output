package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0647vh {
    public final P5 a;
    public final boolean b;
    public final int c;
    public final HashMap d;
    public final Fh e;

    public C0647vh(P5 p5, boolean z, int i, HashMap map, Fh fh) {
        this.a = p5;
        this.b = z;
        this.c = i;
        this.d = map;
        this.e = fh;
    }

    public final String toString() {
        return "ReportToSend(report=" + this.a + ", serviceDataReporterType=" + this.c + ", environment=" + this.e + ", isCrashReport=" + this.b + ", trimmedFields=" + this.d + ')';
    }
}
