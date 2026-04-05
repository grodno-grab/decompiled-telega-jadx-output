package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.concurrent.TimeUnit;
import kotlin.math.MathKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0671wg {
    public final Context a;
    public final SafePackageManager b;
    public final Ra c;
    public final Dc d;
    public final long e;
    public final String f;
    public final String g;

    public C0671wg(Context context, SafePackageManager safePackageManager, Ra ra) {
        this.a = context;
        this.b = safePackageManager;
        this.c = ra;
        Dc dc = new Dc(0);
        dc.a(EnumC0422mg.d, 1);
        dc.a(EnumC0422mg.c, 2);
        this.d = dc;
        this.e = TimeUnit.DAYS.toSeconds(1L);
        this.f = "com.android.vending";
        this.g = "com.huawei.appmarket";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0447ng a(java.util.List r14) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0671wg.a(java.util.List):io.appmetrica.analytics.impl.ng");
    }

    public /* synthetic */ C0671wg(Context context) {
        this(context, new SafePackageManager(), AbstractC0681x1.a());
    }

    public static final int a(C0671wg c0671wg, C0447ng c0447ng, C0447ng c0447ng2) {
        int sign = MathKt.getSign(c0447ng.c - c0447ng2.c);
        return sign == 0 ? ((Number) c0671wg.d.a(c0447ng.d)).intValue() - ((Number) c0671wg.d.a(c0447ng2.d)).intValue() : sign;
    }
}
