package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0217eg {
    public final C0397lg a;
    public final C0740za b;
    public final C0671wg c;
    public final Lazy d = LazyKt.lazy(new C0140bg(this));
    public final Lazy e = LazyKt.lazy(new Zf(this));
    public final Lazy f = LazyKt.lazy(new C0192dg(this));
    public final ArrayList g = new ArrayList();

    public C0217eg(C0397lg c0397lg, C0646vg c0646vg, C0740za c0740za, C0671wg c0671wg) {
        this.a = c0397lg;
        this.b = c0740za;
        this.c = c0671wg;
    }

    public static final Wf a(C0217eg c0217eg) {
        return (Wf) c0217eg.d.getValue();
    }

    public static final void a(C0217eg c0217eg, C0447ng c0447ng, Wf wf) {
        boolean zAreEqual;
        c0217eg.g.add(c0447ng);
        C0671wg c0671wg = c0217eg.c;
        if (c0447ng == null) {
            c0671wg.getClass();
        } else {
            SafePackageManager safePackageManager = c0671wg.b;
            Context context = c0671wg.a;
            String installerPackageName = safePackageManager.getInstallerPackageName(context, context.getPackageName());
            int iOrdinal = c0447ng.d.ordinal();
            if (iOrdinal == 1) {
                zAreEqual = Intrinsics.areEqual(c0671wg.f, installerPackageName);
            } else if (iOrdinal == 2) {
                zAreEqual = Intrinsics.areEqual(c0671wg.g, installerPackageName);
            }
            if (zAreEqual) {
                c0217eg.a(c0447ng);
                return;
            }
        }
        wf.a();
    }

    public final void a(C0447ng c0447ng) {
        C0397lg c0397lg = this.a;
        synchronized (c0397lg) {
            c0397lg.b = c0447ng;
            c0397lg.c = true;
            c0397lg.d.a(c0447ng);
            c0397lg.d.d();
            c0397lg.a(c0397lg.b);
        }
    }
}
