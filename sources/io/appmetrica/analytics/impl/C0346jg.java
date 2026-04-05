package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0346jg implements InterfaceC0243fg {
    public final boolean a;
    public final C0673wi b;
    public final Ve c;
    public final L7 d;
    public final C0546rg e;
    public final Handler f;

    public C0346jg(C0673wi c0673wi, Ve ve, Handler handler) {
        this(c0673wi, ve, handler, ve.s());
    }

    public final void a() {
        if (this.a) {
            return;
        }
        C0673wi c0673wi = this.b;
        ResultReceiverC0596tg resultReceiverC0596tg = new ResultReceiverC0596tg(this.f, this);
        c0673wi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver", resultReceiverC0596tg);
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3("", "", 4098, 0, anonymousInstance);
        m3.m = bundle;
        F4 f4 = c0673wi.a;
        c0673wi.a(C0673wi.a(m3, f4), f4, 1, (Map) null);
    }

    public C0346jg(C0673wi c0673wi, Ve ve, Handler handler, boolean z) {
        this(c0673wi, ve, handler, z, new L7(z), new C0546rg());
    }

    public C0346jg(C0673wi c0673wi, Ve ve, Handler handler, boolean z, L7 l7, C0546rg c0546rg) {
        this.b = c0673wi;
        this.c = ve;
        this.a = z;
        this.d = l7;
        this.e = c0546rg;
        this.f = handler;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0243fg
    public final void a(C0447ng c0447ng) {
        String str = c0447ng == null ? null : c0447ng.a;
        if (this.a) {
            return;
        }
        synchronized (this) {
            L7 l7 = this.d;
            this.e.getClass();
            l7.d = C0546rg.a(str);
            l7.a();
        }
    }

    public final synchronized void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            L7 l7 = this.d;
            l7.c = deferredDeeplinkParametersListener;
            if (l7.a) {
                l7.a(1);
            } else {
                l7.a();
            }
            this.c.u();
        } catch (Throwable th) {
            this.c.u();
            throw th;
        }
    }

    public final synchronized void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            L7 l7 = this.d;
            l7.b = deferredDeeplinkListener;
            if (l7.a) {
                l7.a(1);
            } else {
                l7.a();
            }
            this.c.u();
        } catch (Throwable th) {
            this.c.u();
            throw th;
        }
    }
}
