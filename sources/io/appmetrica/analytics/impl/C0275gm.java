package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0275gm implements ProtobufConverter {
    public final C0719ye a = new C0719ye();
    public final C0237fa b = new C0237fa();
    public final Hm c = new Hm();
    public final C0230f3 d = new C0230f3();
    public final C0433n2 e = new C0433n2();
    public final C0661w6 f = new C0661w6();
    public final Dm g = new Dm();
    public final C0494pd h = new C0494pd();
    public final C9 i = new C9();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0677wm fromModel(C0352jm c0352jm) {
        C0677wm c0677wm = new C0677wm();
        c0677wm.s = c0352jm.u;
        c0677wm.t = c0352jm.v;
        String str = c0352jm.a;
        if (str != null) {
            c0677wm.a = str;
        }
        List list = c0352jm.f;
        if (list != null) {
            c0677wm.f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = c0352jm.g;
        if (list2 != null) {
            c0677wm.g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = c0352jm.b;
        if (list3 != null) {
            c0677wm.c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = c0352jm.h;
        if (list4 != null) {
            c0677wm.o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = c0352jm.i;
        if (map != null) {
            c0677wm.h = this.f.fromModel(map);
        }
        C0694xe c0694xe = c0352jm.s;
        if (c0694xe != null) {
            c0677wm.v = this.a.fromModel(c0694xe);
        }
        String str2 = c0352jm.j;
        if (str2 != null) {
            c0677wm.j = str2;
        }
        String str3 = c0352jm.c;
        if (str3 != null) {
            c0677wm.d = str3;
        }
        String str4 = c0352jm.d;
        if (str4 != null) {
            c0677wm.e = str4;
        }
        String str5 = c0352jm.e;
        if (str5 != null) {
            c0677wm.r = str5;
        }
        c0677wm.i = this.b.fromModel(c0352jm.m);
        String str6 = c0352jm.k;
        if (str6 != null) {
            c0677wm.k = str6;
        }
        String str7 = c0352jm.l;
        if (str7 != null) {
            c0677wm.l = str7;
        }
        c0677wm.m = c0352jm.p;
        c0677wm.b = c0352jm.n;
        c0677wm.q = c0352jm.o;
        RetryPolicyConfig retryPolicyConfig = c0352jm.t;
        c0677wm.w = retryPolicyConfig.maxIntervalSeconds;
        c0677wm.x = retryPolicyConfig.exponentialMultiplier;
        String str8 = c0352jm.q;
        if (str8 != null) {
            c0677wm.n = str8;
        }
        Gm gm = c0352jm.r;
        if (gm != null) {
            this.c.getClass();
            C0652vm c0652vm = new C0652vm();
            c0652vm.a = gm.a;
            c0677wm.p = c0652vm;
        }
        c0677wm.u = c0352jm.w;
        C0179d3 c0179d3 = c0352jm.x;
        if (c0179d3 != null) {
            this.d.getClass();
            C0478om c0478om = new C0478om();
            c0478om.a = c0179d3.a;
            c0677wm.y = c0478om;
        }
        C0408m2 c0408m2 = c0352jm.y;
        if (c0408m2 != null) {
            c0677wm.z = this.e.fromModel(c0408m2);
        }
        c0677wm.A = this.g.fromModel(c0352jm.z);
        c0677wm.B = this.h.fromModel(c0352jm.A);
        c0677wm.C = this.i.fromModel(c0352jm.B);
        return c0677wm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0352jm toModel(C0677wm c0677wm) {
        C0326im c0326im = new C0326im(this.b.toModel(c0677wm.i));
        c0326im.a = c0677wm.a;
        c0326im.j = c0677wm.j;
        c0326im.c = c0677wm.d;
        c0326im.b = Arrays.asList(c0677wm.c);
        c0326im.g = Arrays.asList(c0677wm.g);
        c0326im.f = Arrays.asList(c0677wm.f);
        c0326im.d = c0677wm.e;
        c0326im.e = c0677wm.r;
        c0326im.h = Arrays.asList(c0677wm.o);
        c0326im.k = c0677wm.k;
        c0326im.l = c0677wm.l;
        c0326im.q = c0677wm.m;
        c0326im.o = c0677wm.b;
        c0326im.p = c0677wm.q;
        c0326im.t = c0677wm.s;
        c0326im.u = c0677wm.t;
        c0326im.r = c0677wm.n;
        c0326im.v = c0677wm.u;
        c0326im.w = new RetryPolicyConfig(c0677wm.w, c0677wm.x);
        c0326im.i = this.f.toModel(c0677wm.h);
        C0602tm c0602tm = c0677wm.v;
        if (c0602tm != null) {
            this.a.getClass();
            c0326im.n = new C0694xe(c0602tm.a, c0602tm.b);
        }
        C0652vm c0652vm = c0677wm.p;
        if (c0652vm != null) {
            this.c.getClass();
            c0326im.s = new Gm(c0652vm.a);
        }
        C0478om c0478om = c0677wm.y;
        if (c0478om != null) {
            this.d.getClass();
            c0326im.x = new C0179d3(c0478om.a);
        }
        C0453nm c0453nm = c0677wm.z;
        if (c0453nm != null) {
            c0326im.y = this.e.toModel(c0453nm);
        }
        C0627um c0627um = c0677wm.A;
        if (c0627um != null) {
            this.g.getClass();
            c0326im.z = new Cm(c0627um.a);
        }
        c0326im.A = this.h.toModel(c0677wm.B);
        C0528qm c0528qm = c0677wm.C;
        if (c0528qm != null) {
            this.i.getClass();
            c0326im.B = new B9(c0528qm.a);
        }
        return new C0352jm(c0326im);
    }
}
