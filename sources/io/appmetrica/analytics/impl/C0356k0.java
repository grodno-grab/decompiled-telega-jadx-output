package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0356k0 {
    public final HashMap a = new HashMap();

    public final synchronized C0330j0 a(Q4 q4, PublicLogger publicLogger, We we) {
        C0330j0 c0330j0;
        c0330j0 = (C0330j0) this.a.get(q4.toString());
        if (c0330j0 == null) {
            C0305i0 c0305i0D = we.d();
            c0330j0 = new C0330j0(c0305i0D.a, c0305i0D.b, new C0551rl(publicLogger, "[App Environment]"));
            this.a.put(q4.toString(), c0330j0);
        }
        return c0330j0;
    }

    public final synchronized void a(C0305i0 c0305i0, We we) {
        we.a(c0305i0).b();
    }
}
