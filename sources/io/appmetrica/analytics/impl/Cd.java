package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Cd implements Consumer {
    public final Sg a;
    public final H0 b;
    public final Ld c;

    public Cd(Sg sg, H0 h0, Ld ld) {
        this.a = sg;
        this.b = h0;
        this.c = ld;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(String str) {
        Sg sg = this.a;
        H0 h0 = this.b;
        String str2 = h0.a;
        String str3 = h0.b;
        Integer numValueOf = Integer.valueOf(h0.d);
        H0 h02 = this.b;
        P3 p3 = new P3(str2, str3, numValueOf, h02.e, h02.c);
        Ld ld = this.c;
        EnumC0135bb enumC0135bb = ld.b;
        G0 g0 = ld.a;
        String str4 = g0.c;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(g0.f.a);
        Set set = AbstractC0664w9.a;
        Bundle bundle = new Bundle();
        bundle.putString("payload_crash_id", str4);
        M3 m3 = new M3("", "", enumC0135bb.a, orCreatePublicLogger);
        if (str != null) {
            m3.f(str);
        }
        m3.m = bundle;
        m3.c = ld.a.f.f;
        sg.a(p3, m3, new C0485p4(new Zl(), new C0460o4(), null));
    }
}
