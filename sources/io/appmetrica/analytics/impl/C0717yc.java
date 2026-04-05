package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0717yc extends I2 {
    public C0717yc(Context context, Bf bf, ReporterConfig reporterConfig, C0673wi c0673wi, M9 m9) {
        this(context, c0673wi, new Fh(bf, new CounterConfiguration(reporterConfig), new D8(new C0551rl(LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey), "Crash Environment")), reporterConfig.userProfileID), m9, C0128b4.l().n(), new Rn(), new Eg(), new C0636v6(), new C0176d0(), new Je(m9));
    }

    @Override // io.appmetrica.analytics.impl.I2
    public final String j() {
        return "[ManualReporter]";
    }

    public C0717yc(Context context, C0673wi c0673wi, Fh fh, M9 m9, C0536r6 c0536r6, Rn rn, Eg eg, C0636v6 c0636v6, C0176d0 c0176d0, Je je) {
        super(context, c0673wi, fh, m9, c0536r6, rn, eg, c0636v6, c0176d0, je);
        C0128b4.l().getClass();
    }
}
