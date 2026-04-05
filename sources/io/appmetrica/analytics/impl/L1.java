package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class L1 {
    public static A1 d;
    public final Context a;
    public final InterfaceC0731z1 b;
    public BinderC0706y1 c;

    public L1(Context context, InterfaceC0731z1 interfaceC0731z1) {
        this.a = context;
        this.b = interfaceC0731z1;
    }

    public final void b() {
        C0441na.a(this.a);
        PublicLogger.Companion.init(this.a);
        Context context = this.a;
        InterfaceC0731z1 interfaceC0731z1 = this.b;
        if (d == null) {
            B1 b1 = new B1(context, interfaceC0731z1, new C0181d5(context));
            C0221ek c0221ek = C0441na.I.v;
            E1 e1 = new E1(b1);
            LinkedHashMap linkedHashMap = c0221ek.a;
            Object arrayList = linkedHashMap.get(1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(1, arrayList);
            }
            ((List) arrayList).add(e1);
            d = b1;
        }
        A1 a1 = d;
        if (a1 != null) {
            this.c = new BinderC0706y1(a1);
            C0441na c0441na = C0441na.I;
            c0441na.f = new C0425mj(c0441na.a, new C0450nj(a1));
            ((B1) a1).onCreate();
        }
    }

    public final boolean c(Intent intent) {
        A1 a1 = d;
        if (a1 != null) {
            ((B1) a1).b(intent);
        }
        String action = intent.getAction();
        return (action == null || !StringsKt.startsWith$default(action, "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK", false, 2, (Object) null)) && intent.getData() == null;
    }

    public final void d() {
        d = null;
    }

    public final void a(Intent intent, int i) {
        A1 a1 = d;
        if (a1 != null) {
            ((C0605u0) ((B1) a1).c).a.stopSelf(i);
        }
    }

    public final void c() {
        A1 a1 = d;
        if (a1 != null) {
            ((B1) a1).onDestroy();
        }
    }

    public final int a(Intent intent, int i, int i2) {
        A1 a1 = d;
        if (a1 == null) {
            return 2;
        }
        ((C0605u0) ((B1) a1).c).a.stopSelf(i2);
        return 2;
    }

    public final IBinder a(Intent intent) {
        A1 a1 = d;
        if (a1 != null) {
            ((B1) a1).a(intent);
        }
        String action = intent.getAction();
        if (action != null && StringsKt.startsWith$default(action, "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK", false, 2, (Object) null)) {
            return new Co();
        }
        BinderC0706y1 binderC0706y1 = this.c;
        if (binderC0706y1 != null) {
            return binderC0706y1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coreBinder");
        return null;
    }

    public final void a(Configuration configuration) {
        if (d != null) {
            C0441na.I.v().a(configuration);
        }
    }

    public final void b(Intent intent) {
        A1 a1 = d;
        if (a1 != null) {
            ((B1) a1).c(intent);
        }
    }
}
