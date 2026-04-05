package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0673wi {
    public final F4 a;
    public final Sn b;
    public final C0723yi c;
    public final C0481p0 d;
    public Pl e;
    public final Yj f;

    public C0673wi(C0481p0 c0481p0, Sn sn, F4 f4, Yj yj) {
        this(c0481p0, sn, f4, yj, new C0723yi(c0481p0, yj));
    }

    public final void a(C0647vh c0647vh) {
        Fh fh = c0647vh.e;
        Pl pl = this.e;
        if (pl != null) {
            fh.b.setUuid(((Ol) pl).g());
        } else {
            fh.getClass();
        }
        this.c.a(c0647vh);
    }

    public final void b(String str) {
        Bf bf = this.a.a;
        synchronized (bf) {
            bf.a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
        }
    }

    public C0673wi(C0481p0 c0481p0, Sn sn, F4 f4, Yj yj, C0723yi c0723yi) {
        this.d = c0481p0;
        this.a = f4;
        this.b = sn;
        this.f = yj;
        this.c = c0723yi;
    }

    public final void a(Ol ol) {
        this.e = ol;
        this.a.b.setUuid(ol.g());
    }

    public final void a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (lo.a(bool)) {
            this.a.b.setLocationTracking(bool.booleanValue());
        }
        if (lo.a(bool2)) {
            this.a.b.setDataSendingEnabled(bool2.booleanValue());
        }
        if (lo.a(bool3)) {
            this.a.b.setAdvIdentifiersTracking(bool3.booleanValue(), bool4.booleanValue());
        }
        P5 p5A = P5.a();
        F4 f4 = this.a;
        a(a(p5A, f4), f4, 1, (Map) null);
    }

    public final void a(P5 p5, Fh fh, int i, Map map) {
        String str;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        this.d.b();
        if (!lo.a(map)) {
            p5.setValue(AbstractC0264gb.b(map));
            a(p5, fh);
        }
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str = fh.f;
        }
        a(new C0647vh(p5, false, i, null, new Fh(bf, counterConfiguration, d8, str)));
    }

    public static P5 a(P5 p5, Fh fh) {
        if (AbstractC0664w9.a.contains(Integer.valueOf(p5.d))) {
            p5.c = fh.d();
        }
        return p5;
    }

    public final void a(List list) {
        Bf bf = this.a.a;
        synchronized (bf) {
            bf.a.put("PROCESS_CFG_CUSTOM_HOSTS", lo.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
        }
    }

    public final void a(HashMap map) {
        Bf bf = this.a.a;
        synchronized (bf) {
            bf.a.put("PROCESS_CFG_CLIDS", AbstractC0264gb.b(map));
        }
    }

    public final void a(String str) {
        Bf bf = this.a.a;
        synchronized (bf) {
            bf.a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
        }
    }

    public final C0647vh a(Qn qn, Fh fh) {
        String str;
        String str2;
        this.d.b();
        Sn sn = this.b;
        sn.getClass();
        Gn gn = qn.a;
        if (gn == null) {
            str = "";
        } else {
            str = (String) WrapUtils.getOrDefault(gn.a, "");
        }
        byte[] bArrFromModel = sn.a.fromModel(qn);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey());
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(bArrFromModel, str, 5891, orCreatePublicLogger);
        m3.c = fh.d();
        HashMap map = m3.q;
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str2 = fh.f;
        }
        return new C0647vh(m3, true, 1, map, new Fh(bf, counterConfiguration, d8, str2));
    }
}
