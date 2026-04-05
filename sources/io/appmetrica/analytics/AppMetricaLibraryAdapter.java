package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.impl.Bb;
import io.appmetrica.analytics.impl.C0098a0;
import io.appmetrica.analytics.impl.C0124b0;
import io.appmetrica.analytics.impl.C0128b4;
import io.appmetrica.analytics.impl.Cb;
import io.appmetrica.analytics.impl.F0;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: loaded from: classes4.dex */
public class AppMetricaLibraryAdapter {
    private static F0 a = new F0();

    public static void activate(Context context) {
        F0 f0 = a;
        if (!f0.a.a.a(context).a) {
            ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null", new Object[0]);
            return;
        }
        Cb cb = f0.b;
        Context applicationContext = context.getApplicationContext();
        cb.getClass();
        C0128b4.l().g.a(applicationContext);
        C0128b4.l().b().a(applicationContext, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }

    public static void reportEvent(String str, String str2, String str3) {
        a.a(str, str2, str3);
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        F0 f0 = a;
        if (f0.a.c.a((Void) null).a) {
            f0.b.getClass();
            ModulesFacade.setAdvIdentifiersTracking(z);
        }
    }

    public static void setProxy(F0 f0) {
        a = f0;
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        F0 f0 = a;
        f0.getClass();
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Subscribe for auto-collected data with api key: " + ApiKeyUtils.createPartialApiKey(str), new Object[0]);
        Bb bb = f0.a;
        if (bb.g.a(str).a && bb.a.a(context).a) {
            f0.b.getClass();
            C0128b4.l().g.a(context);
            C0124b0 c0124b0B = C0128b4.l().b();
            c0124b0B.c.a().executeDelayed(new C0098a0(c0124b0B, context), c0124b0B.d);
            ModulesFacade.subscribeForAutoCollectedData(context, str);
        }
    }

    public static void activate(Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        F0 f0 = a;
        Bb bb = f0.a;
        if (bb.a.a(context).a && bb.b.a(appMetricaLibraryAdapterConfig).a) {
            Cb cb = f0.b;
            Context applicationContext = context.getApplicationContext();
            cb.getClass();
            C0128b4.l().g.a(applicationContext);
            C0128b4.l().b().a(applicationContext, appMetricaLibraryAdapterConfig);
            return;
        }
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null or invalid config", new Object[0]);
    }
}
