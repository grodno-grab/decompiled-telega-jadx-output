package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.calls.DahlCallRepositoryKt;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0291hc extends I2 implements Ia {
    public static final Long r = Long.valueOf(TimeUnit.SECONDS.toMillis(1));
    public final C0567sc p;
    public final C0317ic q;

    public C0291hc(C0567sc c0567sc) {
        super(c0567sc.b(), c0567sc.i(), c0567sc.h(), c0567sc.d(), c0567sc.f(), c0567sc.j(), c0567sc.g(), c0567sc.c(), c0567sc.a(), c0567sc.e());
        this.p = c0567sc;
        this.q = new C0317ic(this);
        l();
    }

    public final void a(AppMetricaConfig appMetricaConfig, C0381l0 c0381l0) {
        if (c0381l0.b) {
            clearAppEnvironment();
        }
        List<String> list = c0381l0.a;
        if (!CollectionUtils.isNullOrEmpty(list)) {
            this.b.b.addAutoCollectedDataSubscribers(list);
        }
        a(appMetricaConfig.appEnvironment);
        b(appMetricaConfig.errorEnvironment);
        Boolean bool = (Boolean) WrapUtils.getOrDefault(appMetricaConfig.nativeCrashReporting, Boolean.TRUE);
        boolean zBooleanValue = bool.booleanValue();
        this.c.info("native crash reporting enabled: %b", bool);
        if (zBooleanValue) {
            Bd bd = this.p.c;
            Context context = this.a;
            bd.d = new H0(this.b.b.getApiKey(), bd.a.a.getAsString("PROCESS_CFG_PACKAGE_NAME"), CounterConfigurationReporterType.MAIN, bd.a.a.getAsInteger("PROCESS_CFG_PROCESS_ID").intValue(), bd.a.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), this.b.d());
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context);
            H0 h0 = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                NativeCrashClientModule nativeCrashClientModule = bd.b;
                I0 i0 = bd.c;
                H0 h02 = bd.d;
                if (h02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nativeCrashMetadata");
                } else {
                    h0 = h02;
                }
                i0.getClass();
                nativeCrashClientModule.initHandling(context, new NativeCrashClientConfig(absolutePath, I0.a(h0)));
            }
        }
        C0317ic c0317ic = this.q;
        synchronized (c0317ic) {
            try {
                Integer num = appMetricaConfig.anrMonitoringTimeout;
                c0317ic.a = num != null ? num.intValue() : 5;
                Boolean bool2 = appMetricaConfig.anrMonitoring;
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                if (bool2.booleanValue()) {
                    c0317ic.b.a(c0317ic.a);
                } else {
                    c0317ic.b.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void b(Activity activity) {
        if (this.p.i.a(activity, EnumC0480p.PAUSED)) {
            this.c.info("Pause session", new Object[0]);
            c(activity != null ? activity.getClass().getSimpleName() : null);
            C0203e2 c0203e2 = this.p.g;
            synchronized (c0203e2) {
                for (C0178d2 c0178d2 : c0203e2.a) {
                    if (!c0178d2.d) {
                        c0178d2.d = true;
                        c0178d2.b.executeDelayed(c0178d2.e, c0178d2.c);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void c() {
        C0317ic c0317ic = this.q;
        synchronized (c0317ic) {
            c0317ic.b.a(c0317ic.a);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final List<String> f() {
        return this.b.a.b();
    }

    @Override // io.appmetrica.analytics.impl.I2
    public final String j() {
        return "[MainReporter]";
    }

    @Override // io.appmetrica.analytics.impl.I2
    public final void k() {
        super.k();
        C0128b4.l().m().c();
    }

    public final void l() {
        C0673wi c0673wi = this.h;
        c0673wi.c.a(this.b.a);
        C0203e2 c0203e2 = this.p.g;
        C0265gc c0265gc = new C0265gc(this);
        long jLongValue = r.longValue();
        synchronized (c0203e2) {
            c0203e2.a(c0265gc, jLongValue);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(String str, boolean z) {
        this.c.info("App opened via deeplink: " + WrapUtils.wrapToTag(str), new Object[0]);
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        HashMap map = new HashMap();
        map.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, "open");
        map.put(DahlCallRepositoryKt.QUERY_JOIN_LINK, str);
        map.put("auto", Boolean.valueOf(z));
        String strB = AbstractC0264gb.b(map);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(strB, "", 8208, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(EnumC0430n enumC0430n) {
        if (enumC0430n == EnumC0430n.b) {
            this.c.info("Enable activity auto tracking", new Object[0]);
            return;
        }
        this.c.warning("Could not enable activity auto tracking. " + enumC0430n.a, new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(Activity activity) {
        if (this.p.i.a(activity, EnumC0480p.RESUMED)) {
            this.c.info("Resume session", new Object[0]);
            d(activity != null ? activity.getClass().getSimpleName() : null);
            C0203e2 c0203e2 = this.p.g;
            synchronized (c0203e2) {
                for (C0178d2 c0178d2 : c0203e2.a) {
                    if (c0178d2.d) {
                        c0178d2.d = false;
                        c0178d2.b.remove(c0178d2.e);
                        C0291hc c0291hc = c0178d2.a.a;
                        c0291hc.h.c.b(c0291hc.b.a);
                    }
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia, io.appmetrica.analytics.impl.Hc
    public final void a(Location location) {
        this.b.b.setManualLocation(location);
        this.c.info("Set location: %s", location);
    }

    @Override // io.appmetrica.analytics.impl.Ia, io.appmetrica.analytics.impl.Hc
    public final void a(boolean z) {
        this.b.b.setLocationTracking(z);
    }

    @Override // io.appmetrica.analytics.impl.Ia, io.appmetrica.analytics.impl.Hc
    public final void a(boolean z, boolean z2) {
        this.c.info("Set advIdentifiersTracking to %s", Boolean.valueOf(z));
        this.b.b.setAdvIdentifiersTracking(z, z2);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(Ho ho) {
        PublicLogger publicLogger = this.c;
        synchronized (ho) {
            ho.b = publicLogger;
        }
        Iterator it = ho.a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(publicLogger);
        }
        ho.a.clear();
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(AnrListener anrListener) {
        this.q.a(anrListener);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void a(ExternalAttribution externalAttribution) {
        this.c.info("External attribution received: %s", externalAttribution);
        C0673wi c0673wi = this.h;
        byte[] bytes = externalAttribution.toBytes();
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(bytes, "", 42, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.impl.I2, io.appmetrica.analytics.impl.Ia, io.appmetrica.analytics.impl.Hc
    public final void a(String str, String str2) {
        super.a(str, str2);
        Bd bd = this.p.c;
        String strD = this.b.d();
        H0 h0 = bd.d;
        if (h0 != null) {
            H0 h02 = new H0(h0.a, h0.b, h0.c, h0.d, h0.e, strD);
            bd.d = h02;
            NativeCrashClientModule nativeCrashClientModule = bd.b;
            bd.c.getClass();
            nativeCrashClientModule.updateAppMetricaMetadata(I0.a(h02));
        }
    }

    @Override // io.appmetrica.analytics.impl.Ia, io.appmetrica.analytics.impl.Hc
    public final void a(String str) {
        this.c.info("Add auto collected data subscriber: %s", str);
        this.b.b.addAutoCollectedDataSubscriber(str);
    }
}
