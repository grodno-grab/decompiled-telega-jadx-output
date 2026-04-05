package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0141bh extends Rg {
    public final C0669we b;
    public final ProtobufStateStorage c;
    public final C0707y2 d;
    public final C0152c2 e;
    public final C0532r2 f;

    public C0141bh(X4 x4, C0669we c0669we) {
        this(x4, c0669we, ((Rm) Pm.a(T1.class)).create(x4.getContext()), new C0707y2(x4.getContext()), new C0152c2(), new C0532r2(x4.getContext()));
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        X4 x4 = this.a;
        x4.b.toString();
        if (!x4.t.c() || !x4.x()) {
            return false;
        }
        T1 t1 = (T1) this.c.read();
        List list = t1.a;
        C0682x2 c0682x2 = t1.b;
        C0707y2 c0707y2 = this.d;
        c0707y2.getClass();
        T1 t12 = null;
        C0682x2 c0682x2A = AndroidUtils.isApiAchieved(28) ? C0607u2.a(c0707y2.a, c0707y2.b) : null;
        List list2 = t1.c;
        List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f.a, "getting available providers", "location manager", Collections.emptyList(), new C0508q2());
        C0669we c0669we = this.b;
        Context context = this.a.a;
        c0669we.getClass();
        ArrayList arrayListA = new Pi(context, new SafePackageManager()).a();
        if (CollectionUtils.areCollectionsEqual(arrayListA, list)) {
            arrayListA = null;
        }
        if (arrayListA != null || !lo.a(c0682x2, c0682x2A) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
            if (arrayListA != null) {
                list = arrayListA;
            }
            t12 = new T1(list, c0682x2A, list3);
        }
        if (t12 != null) {
            C0365k9 c0365k9 = x4.n;
            P5 p5A = P5.a(p5, t12.a, t12.b, this.e, t12.c);
            c0365k9.a(p5A, Rk.a(c0365k9.c.b(p5A), p5A.i));
            long jCurrentTimeSeconds = c0365k9.i.currentTimeSeconds();
            c0365k9.k = jCurrentTimeSeconds;
            c0365k9.a.a(jCurrentTimeSeconds).b();
            this.c.save(t12);
            return false;
        }
        if (!x4.A()) {
            return false;
        }
        C0365k9 c0365k92 = x4.n;
        P5 p5A2 = P5.a(p5, t1.a, t1.b, this.e, t1.c);
        c0365k92.a(p5A2, Rk.a(c0365k92.c.b(p5A2), p5A2.i));
        long jCurrentTimeSeconds2 = c0365k92.i.currentTimeSeconds();
        c0365k92.k = jCurrentTimeSeconds2;
        c0365k92.a.a(jCurrentTimeSeconds2).b();
        return false;
    }

    public C0141bh(X4 x4, C0669we c0669we, ProtobufStateStorage protobufStateStorage, C0707y2 c0707y2, C0152c2 c0152c2, C0532r2 c0532r2) {
        super(x4);
        this.b = c0669we;
        this.c = protobufStateStorage;
        this.d = c0707y2;
        this.e = c0152c2;
        this.f = c0532r2;
    }
}
