package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Sb implements Pb, ToggleObserver {
    public final ArrayList a = new ArrayList();
    public final IHandlerExecutor b = C0441na.k().w().b();
    public Kn c;
    public boolean d;

    public final void a(Toggle toggle) {
        Kn kn = new Kn(toggle);
        this.c = kn;
        kn.c.registerObserver(this, true);
    }

    public final void b(Object obj) {
        Kn kn = this.c;
        if (kn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            kn = null;
        }
        kn.b.b(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.ToggleObserver
    public final void onStateChanged(final boolean z) {
        this.b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.Sb$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Sb.a(this.f$0, z);
            }
        });
    }

    public final void a(final LocationControllerObserver locationControllerObserver, final boolean z) {
        this.b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.Sb$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Sb.a(this.f$0, locationControllerObserver, z);
            }
        });
    }

    public static final void a(Sb sb, LocationControllerObserver locationControllerObserver, boolean z) {
        sb.a.add(locationControllerObserver);
        if (z) {
            if (sb.d) {
                locationControllerObserver.startLocationTracking();
            } else {
                locationControllerObserver.stopLocationTracking();
            }
        }
    }

    public static final void a(Sb sb, boolean z) {
        if (sb.d != z) {
            sb.d = z;
            Function1 function1 = z ? Qb.a : Rb.a;
            Iterator it = sb.a.iterator();
            while (it.hasNext()) {
                function1.invoke((LocationControllerObserver) it.next());
            }
        }
    }

    public final void a(Object obj) {
        Kn kn = this.c;
        if (kn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            kn = null;
        }
        kn.b.a(obj);
    }

    public final void a(boolean z) {
        Kn kn = this.c;
        if (kn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            kn = null;
        }
        kn.a.a(z);
    }
}
