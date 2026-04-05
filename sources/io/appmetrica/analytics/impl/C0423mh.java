package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0423mh extends Rg {
    public final C0595tf b;
    public final xo c;
    public final SafePackageManager d;
    public final TimeProvider e;

    public C0423mh(X4 x4) {
        this(x4, x4.u(), C0441na.k().t(), new SafePackageManager(), new SystemTimeProvider());
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        X4 x4 = this.a;
        if (this.c.d()) {
            return false;
        }
        P5 p5A = ((C0373kh) x4.k.a()).e ? P5.a(p5, EnumC0135bb.EVENT_TYPE_APP_UPDATE) : P5.a(p5, EnumC0135bb.EVENT_TYPE_INIT);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appInstaller", (String) WrapUtils.getOrDefault(this.d.getInstallerPackageName(x4.a, x4.b.a), ""));
            C0595tf c0595tf = this.b;
            c0595tf.h.a(c0595tf.a);
            jSONObject.put("preloadInfo", ((C0521qf) c0595tf.c()).b());
        } catch (Throwable unused) {
        }
        p5A.setValue(jSONObject.toString());
        C0365k9 c0365k9 = x4.n;
        c0365k9.a(p5A, Rk.a(c0365k9.c.b(p5A), p5A.i));
        xo xoVar = this.c;
        synchronized (xoVar) {
            yo yoVar = xoVar.a;
            yoVar.a(yoVar.a().put("init_event_done", true));
        }
        this.c.a(this.e.currentTimeMillis());
        return false;
    }

    public C0423mh(X4 x4, xo xoVar, C0595tf c0595tf, SafePackageManager safePackageManager, SystemTimeProvider systemTimeProvider) {
        super(x4);
        this.c = xoVar;
        this.b = c0595tf;
        this.d = safePackageManager;
        this.e = systemTimeProvider;
    }
}
