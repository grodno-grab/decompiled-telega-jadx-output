package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0730z0 {
    public static boolean a() {
        boolean z;
        synchronized (C0705y0.class) {
            z = C0705y0.f;
        }
        return z;
    }

    public static void b() {
        synchronized (C0705y0.class) {
            C0705y0.f = true;
        }
    }
}
