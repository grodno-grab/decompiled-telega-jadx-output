package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0522qg implements InterfaceC0372kg {
    public final HashSet a;
    public boolean b;
    public C0447ng c;

    public C0522qg() {
        this(C0441na.k().u());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0372kg
    public final synchronized void a(C0447ng c0447ng) {
        if (c0447ng != null) {
            try {
                LoggerStorage.getMainPublicOrAnonymousLogger().info("Received referrer from source %s: %s", c0447ng.d.a, c0447ng.a);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = c0447ng;
        this.b = true;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0243fg) it.next()).a(this.c);
        }
        this.a.clear();
    }

    public C0522qg(C0397lg c0397lg) {
        this.a = new HashSet();
        c0397lg.a(new C0701xl(this));
        c0397lg.a();
    }

    public final synchronized void a(InterfaceC0243fg interfaceC0243fg) {
        this.a.add(interfaceC0243fg);
        if (this.b) {
            interfaceC0243fg.a(this.c);
            this.a.remove(interfaceC0243fg);
        }
    }
}
