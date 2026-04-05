package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0592tc implements F8 {
    public final Qg a;
    public final We b;
    public final String c = "activation_unlock_event_sending";
    public final AtomicBoolean d;

    public C0592tc(Qg qg, C0460o4 c0460o4, We we) {
        this.a = qg;
        this.b = we;
        this.d = new AtomicBoolean(we.a(false) || a(c0460o4));
    }

    public final void a(String str) {
        try {
            Qj qj = AbstractC0475oj.a;
            String str2 = this.c;
            JSONObject jSONObjectPut = new JSONObject().put("source", str).put("framework", FrameworkDetector.framework());
            M9 m9I = C0441na.I.i();
            Bundle applicationMetaData = m9I.d.getApplicationMetaData(m9I.a);
            JSONObject jSONObjectPut2 = jSONObjectPut.put("appmetrica_plugin_id", applicationMetaData != null ? applicationMetaData.getString("io.appmetrica.analytics.plugin_id") : null);
            C0426mk c0426mk = C0441na.I.D;
            String string = jSONObjectPut2.put("activation_offset", TimeUnit.SECONDS.convert(c0426mk.a.currentTimeMillis() - c0426mk.b, TimeUnit.MILLISECONDS)).toString();
            qj.getClass();
            qj.a(new Oj(str2, string));
        } catch (Throwable unused) {
        }
    }

    @Override // io.appmetrica.analytics.impl.F8
    public final boolean b() {
        String str;
        if (!this.d.get() && (str = ((C0373kh) this.a.a()).m) != null && !Intrinsics.areEqual(str, "629a824d-c717-4ba5-bc0f-3f3968554d01") && this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a("activation");
        }
        return this.d.get();
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.b.b(true);
            a("timer");
        }
    }

    public static boolean a(C0460o4 c0460o4) {
        String str = c0460o4.a;
        return (str == null || Intrinsics.areEqual(str, "629a824d-c717-4ba5-bc0f-3f3968554d01")) ? false : true;
    }
}
