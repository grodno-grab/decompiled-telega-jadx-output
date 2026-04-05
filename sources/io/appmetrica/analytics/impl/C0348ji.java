package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ji, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0348ji implements Sa {
    public final Context a;
    public final Bf b;
    public final C0673wi c;
    public final Handler d;
    public final Ol e;
    public final C0567sc f;
    public final LinkedHashMap g;
    public final En h;
    public final List i;
    public C0291hc j;
    public C0387l6 k;

    public C0348ji(Context context, Bf bf, C0673wi c0673wi, Handler handler, Ol ol) {
        this.a = context;
        this.b = bf;
        this.c = c0673wi;
        this.d = handler;
        this.e = ol;
        this.f = new C0567sc(context, bf, c0673wi, ol);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        this.h = new En(new C0399li(linkedHashMap));
        this.i = CollectionsKt.listOf((Object[]) new String[]{"20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"});
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.Ta
    public final Sa a() {
        return this;
    }

    public final C0348ji b() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Sa
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized C0291hc b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0381l0 c0381l0) {
        C0291hc c0291hc;
        try {
            c0291hc = this.j;
            if (c0291hc != null) {
                C0567sc c0567sc = this.f;
                c0567sc.getClass();
                publicLogger.info("Update anonymous config with value " + appMetricaConfig.toJson(), new Object[0]);
                c0567sc.f.b.applyFromAnonymousConfig(appMetricaConfig);
            } else {
                this.h.a(appMetricaConfig.apiKey);
                C0567sc c0567sc2 = this.f;
                c0567sc2.getClass();
                publicLogger.info("Update anonymous config with value " + appMetricaConfig.toJson(), new Object[0]);
                c0567sc2.f.b.applyFromAnonymousConfig(appMetricaConfig);
                c0291hc = new C0291hc(this.f);
                c0291hc.i = new C0467ob(this.d, c0291hc);
                Ol ol = this.e;
                Fh fh = c0291hc.b;
                if (ol != null) {
                    fh.b.setUuid(ol.g());
                } else {
                    fh.getClass();
                }
                c0291hc.a(appMetricaConfig, c0381l0);
                c0291hc.k();
                this.c.f.c = new C0322ii(c0291hc);
                this.g.put(appMetricaConfig.apiKey, c0291hc);
                this.j = c0291hc;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0291hc;
    }

    @Override // io.appmetrica.analytics.impl.Sa
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized C0291hc a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0381l0 c0381l0) {
        C0291hc c0291hc;
        try {
            c0291hc = this.j;
            if (c0291hc != null) {
                this.f.a(appMetricaConfig, publicLogger);
                c0291hc.a(appMetricaConfig, c0381l0);
                C0128b4.l().getClass();
                this.g.put(appMetricaConfig.apiKey, c0291hc);
            } else {
                this.h.a(appMetricaConfig.apiKey);
                this.f.a(appMetricaConfig, publicLogger);
                c0291hc = new C0291hc(this.f);
                c0291hc.i = new C0467ob(this.d, c0291hc);
                Ol ol = this.e;
                Fh fh = c0291hc.b;
                if (ol != null) {
                    fh.b.setUuid(ol.g());
                } else {
                    fh.getClass();
                }
                c0291hc.a(appMetricaConfig, c0381l0);
                c0291hc.k();
                this.c.f.c = new C0322ii(c0291hc);
                this.g.put(appMetricaConfig.apiKey, c0291hc);
                C0128b4.l().getClass();
                this.j = c0291hc;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0291hc;
    }

    @Override // io.appmetrica.analytics.impl.Sa
    public final synchronized Ra b(ReporterConfig reporterConfig) {
        Ra ra;
        try {
            ra = (Ra) this.g.get(reporterConfig.apiKey);
            if (ra == null) {
                if (!this.i.contains(reporterConfig.apiKey)) {
                    this.e.i();
                }
                Context context = this.a;
                C0717yc c0717yc = new C0717yc(context, this.b, reporterConfig, this.c, new M9(context));
                c0717yc.i = new C0467ob(this.d, c0717yc);
                Ol ol = this.e;
                Fh fh = c0717yc.b;
                if (ol != null) {
                    fh.b.setUuid(ol.g());
                } else {
                    fh.getClass();
                }
                c0717yc.k();
                this.g.put(reporterConfig.apiKey, c0717yc);
                ra = c0717yc;
            }
        } catch (Throwable th) {
            throw th;
        }
        return ra;
    }

    @Override // io.appmetrica.analytics.impl.Sa
    public final synchronized void a(ReporterConfig reporterConfig) {
        try {
            if (this.g.containsKey(reporterConfig.apiKey)) {
                LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey).warning("Reporter with apiKey=%s already exists.", ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey));
            } else {
                b(reporterConfig);
                ImportantLogger.INSTANCE.info("AppMetrica", "Activate reporter with APIKey " + ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey), new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.Sa
    public final synchronized Ua a(AppMetricaConfig appMetricaConfig) {
        C0387l6 c0387l6;
        try {
            c0387l6 = this.k;
            if (c0387l6 != null) {
                c0387l6.a(appMetricaConfig);
            } else {
                C0387l6 c0387l62 = new C0387l6(new C0412m6(this.b, this.f.e, this.c, appMetricaConfig));
                this.k = c0387l62;
                c0387l6 = c0387l62;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0387l6;
    }
}
