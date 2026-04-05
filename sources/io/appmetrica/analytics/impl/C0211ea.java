package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0211ea {
    public static final C0211ea d = new C0211ea();
    public final C0568sd a = new C0568sd();
    public final ServiceComponentsInitializer b = AbstractC0144bk.a();
    public boolean c = false;

    public final void a(Context context) {
        C0137bd c0137bd;
        C0441na.a(context);
        this.b.onCreate(context);
        this.a.getClass();
        List<String> listA = C0441na.I.s.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (String str : listA) {
            Object objLoadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(str, ModuleServiceEntryPoint.class);
            if (objLoadAndInstantiateClassWithDefaultConstructor == null) {
                c0137bd = new C0137bd(str, false);
            } else {
                C0441na.I.p().a((ModuleServiceEntryPoint<Object>) objLoadAndInstantiateClassWithDefaultConstructor);
                c0137bd = new C0137bd(str, true);
            }
            arrayList.add(c0137bd);
        }
        new C0451nk(C0441na.I.D().d).a(context);
        wo woVar = C0441na.I.D().c;
        synchronized (woVar) {
            woVar.a.a();
        }
        C0441na.I.q().a();
        a().a(arrayList);
    }

    public final void b(Context context) {
        if (this.c) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.c) {
                    a(context);
                    this.c = true;
                }
            } finally {
            }
        }
    }

    public static C0163cd a() {
        C0376kk c0376kk = C0441na.I.d;
        if (c0376kk.b == null) {
            synchronized (c0376kk) {
                try {
                    if (c0376kk.b == null) {
                        c0376kk.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-SC");
                        c0376kk.b = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return new C0163cd(c0376kk.b, C0441na.I.y(), "service_modules", new SystemTimeProvider());
    }
}
