package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class L0 {
    public final IHandlerExecutor a = C0128b4.l().g().a();
    public final C0730z0 b;
    public final Qe c;
    public final Te d;

    public L0() {
        C0730z0 c0730z0 = new C0730z0();
        this.b = c0730z0;
        this.c = new Qe(c0730z0);
        this.d = new Te();
    }

    public final void a(final PluginErrorDetails pluginErrorDetails) {
        Qe qe = this.c;
        qe.a.a(null);
        qe.b.a(pluginErrorDetails);
        Te te = this.d;
        Intrinsics.checkNotNull(pluginErrorDetails);
        te.getClass();
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.L0$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                L0.a(this.f$0, pluginErrorDetails);
            }
        });
    }

    public final void a(final PluginErrorDetails pluginErrorDetails, final String str) {
        Qe qe = this.c;
        qe.a.a(null);
        qe.b.a(pluginErrorDetails);
        if (qe.d.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).a) {
            Te te = this.d;
            Intrinsics.checkNotNull(pluginErrorDetails);
            te.getClass();
            this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.L0$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    L0.a(this.f$0, pluginErrorDetails, str);
                }
            });
        }
    }

    public final void a(final String str, final String str2, final PluginErrorDetails pluginErrorDetails) {
        Qe qe = this.c;
        qe.a.a(null);
        qe.c.a(str);
        Te te = this.d;
        Intrinsics.checkNotNull(str);
        te.getClass();
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.L0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                L0.a(this.f$0, str, str2, pluginErrorDetails);
            }
        });
    }

    public static final void a(L0 l0, PluginErrorDetails pluginErrorDetails, String str) {
        l0.b.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        Intrinsics.checkNotNull(c0705y0);
        C0342jc c0342jcI = c0705y0.f().i();
        Intrinsics.checkNotNull(c0342jcI);
        c0342jcI.a.getPluginExtension().reportError(pluginErrorDetails, str);
    }

    public static final void a(L0 l0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        l0.b.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        Intrinsics.checkNotNull(c0705y0);
        C0342jc c0342jcI = c0705y0.f().i();
        Intrinsics.checkNotNull(c0342jcI);
        c0342jcI.a.getPluginExtension().reportError(str, str2, pluginErrorDetails);
    }

    public static final void a(L0 l0, PluginErrorDetails pluginErrorDetails) {
        l0.b.getClass();
        C0705y0 c0705y0 = C0705y0.e;
        Intrinsics.checkNotNull(c0705y0);
        C0342jc c0342jcI = c0705y0.f().i();
        Intrinsics.checkNotNull(c0342jcI);
        c0342jcI.a.getPluginExtension().reportUnhandledException(pluginErrorDetails);
    }
}
