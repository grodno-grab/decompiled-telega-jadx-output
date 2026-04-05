package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.impl.AbstractC0449ni;
import io.appmetrica.analytics.impl.C0240fd;
import io.appmetrica.analytics.impl.C0292hd;
import io.appmetrica.analytics.impl.C0318id;
import io.appmetrica.analytics.impl.C0343jd;
import io.appmetrica.analytics.impl.C0369kd;
import io.appmetrica.analytics.impl.C0394ld;
import io.appmetrica.analytics.impl.C0419md;
import io.appmetrica.analytics.impl.C0444nd;
import io.appmetrica.analytics.impl.C0730z0;

/* JADX INFO: loaded from: classes4.dex */
public final class ModulesFacade {
    public static final int EXTERNAL_ATTRIBUTION_ADJUST = 2;
    public static final int EXTERNAL_ATTRIBUTION_AIRBRIDGE = 5;
    public static final int EXTERNAL_ATTRIBUTION_APPSFLYER = 1;
    public static final int EXTERNAL_ATTRIBUTION_KOCHAVA = 3;
    public static final int EXTERNAL_ATTRIBUTION_SINGULAR = 6;
    public static final int EXTERNAL_ATTRIBUTION_TENJIN = 4;
    private static C0444nd a = new C0444nd();

    public static IModuleReporter getModuleReporter(Context context, String str) {
        C0444nd c0444nd = a;
        C0240fd c0240fd = c0444nd.b;
        c0240fd.b.a(context);
        c0240fd.d.a(str);
        c0444nd.c.a.a(context.getApplicationContext().getApplicationContext());
        return AbstractC0449ni.a.a(context.getApplicationContext(), str);
    }

    public static boolean isActivatedForApp() {
        C0444nd c0444nd = a;
        c0444nd.b.getClass();
        c0444nd.c.getClass();
        c0444nd.a.getClass();
        return C0730z0.a();
    }

    public static void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, Boolean.TRUE);
    }

    public static void reportEvent(ModuleEvent moduleEvent) {
        C0444nd c0444nd = a;
        c0444nd.b.a.a(null);
        c0444nd.c.getClass();
        c0444nd.d.execute(new C0318id(c0444nd, moduleEvent));
    }

    public static void reportExternalAttribution(int i, String str) {
        C0444nd c0444nd = a;
        c0444nd.b.getClass();
        c0444nd.c.getClass();
        c0444nd.d.execute(new C0343jd(c0444nd, i, str));
    }

    public static void sendEventsBuffer() {
        C0444nd c0444nd = a;
        c0444nd.b.getClass();
        c0444nd.c.getClass();
        AppMetrica.sendEventsBuffer();
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        C0444nd c0444nd = a;
        c0444nd.b.getClass();
        c0444nd.c.getClass();
        c0444nd.d.execute(new C0369kd(c0444nd, z));
    }

    public static void setProxy(C0444nd c0444nd) {
        a = c0444nd;
    }

    public static void setSessionExtra(String str, byte[] bArr) {
        C0444nd c0444nd = a;
        c0444nd.b.c.a(str);
        c0444nd.c.getClass();
        c0444nd.d.execute(new C0394ld(c0444nd, str, bArr));
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        C0444nd c0444nd = a;
        C0240fd c0240fd = c0444nd.b;
        c0240fd.b.a(context);
        c0240fd.d.a(str);
        c0444nd.c.a.a(context.getApplicationContext());
        c0444nd.d.execute(new C0419md(str));
    }

    public static void reportAdRevenue(AdRevenue adRevenue, Boolean bool) {
        C0444nd c0444nd = a;
        boolean zBooleanValue = bool.booleanValue();
        c0444nd.b.getClass();
        c0444nd.c.getClass();
        c0444nd.d.execute(new C0292hd(c0444nd, adRevenue, zBooleanValue));
    }
}
