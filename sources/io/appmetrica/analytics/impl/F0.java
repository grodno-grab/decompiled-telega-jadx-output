package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ModulesFacade;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class F0 {
    public final Bb a = new Bb(C0128b4.l().d());
    public final Cb b = new Cb();
    public final Eb c = new Eb();

    public final void a(final String str, final String str2, final String str3) {
        Bb bb = this.a;
        if (bb.c.a((Void) null).a && bb.d.a(str).a && bb.e.a(str2).a && bb.f.a(str3).a) {
            this.b.getClass();
            ((C0739z9) C0128b4.l().c.a()).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.F0$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    F0.a(this.f$0, str, str2, str3);
                }
            });
            return;
        }
        String str4 = "Failed report event from sender: " + str + " with name = " + str2 + " and payload = " + str3;
        PublicLogger.Companion.getAnonymousInstance().warning("[AppMetricaLibraryAdapterProxy]" + str4, new Object[0]);
    }

    public static final void a(F0 f0, String str, String str2, String str3) {
        List list;
        Context contextA;
        Eb eb = f0.c;
        eb.getClass();
        if (str == null) {
            str = "null";
        }
        Pair pair = TuplesKt.to("sender", str);
        if (str2 == null) {
            str2 = "null";
        }
        Pair pair2 = TuplesKt.to("event", str2);
        if (str3 == null) {
            str3 = "null";
        }
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(pair, pair2, TuplesKt.to("payload", str3));
        ModuleEvent.Builder builderWithName = ModuleEvent.newBuilder(4).withName("appmetrica_system_event_42");
        synchronized (eb) {
            try {
                if (eb.a == null && (contextA = C0128b4.l().g.a()) != null) {
                    eb.a = CollectionsKt.listOf((Object[]) new InterfaceC0579t[]{new Pd(), new C0250fn(contextA), new Jo()});
                }
                list = eb.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0579t) it.next()).a(mapMutableMapOf);
            }
        }
        ModulesFacade.reportEvent(builderWithName.withAttributes(mapMutableMapOf).build());
    }
}
