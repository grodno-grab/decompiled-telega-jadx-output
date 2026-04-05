package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0387l6 implements Ua {
    public final C0412m6 a;
    public final Fh b;

    public C0387l6(C0412m6 c0412m6) {
        this.a = c0412m6;
        this.b = c0412m6.a();
        C0128b4.l().getClass();
    }

    @Override // io.appmetrica.analytics.impl.Ua
    public final void a(Qn qn) {
        C0673wi c0673wi = this.a.a;
        C0647vh c0647vhA = c0673wi.a(qn, this.b);
        Fh fh = c0647vhA.e;
        Pl pl = c0673wi.e;
        if (pl != null) {
            fh.b.setUuid(((Ol) pl).g());
        } else {
            fh.getClass();
        }
        c0673wi.c.b(c0647vhA);
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Unhandled exception received: " + qn, new Object[0]);
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        Map<String, String> map = appMetricaConfig.errorEnvironment;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Fh fh = this.b;
                String key = entry.getKey();
                String value = entry.getValue();
                synchronized (fh) {
                    D8 d8 = fh.c;
                    d8.b.b(d8.a, key, value);
                }
            }
        }
    }
}
