package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0444nd {
    public final C0730z0 a;
    public final C0240fd b;
    public final C0618ud c;
    public final IHandlerExecutor d;

    public C0444nd() {
        C0730z0 c0730z0D = C0128b4.l().d();
        this.a = c0730z0D;
        this.b = new C0240fd(c0730z0D);
        this.c = new C0618ud();
        this.d = C0128b4.l().g().a();
    }

    public static final Ia a(C0444nd c0444nd) {
        c0444nd.a.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        Intrinsics.checkNotNull(c0705y0);
        C0342jc c0342jcI = c0705y0.f().i();
        Intrinsics.checkNotNull(c0342jcI);
        return c0342jcI.a;
    }
}
