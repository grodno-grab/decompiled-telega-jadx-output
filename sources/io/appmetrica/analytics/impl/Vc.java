package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;

/* JADX INFO: loaded from: classes4.dex */
public final class Vc implements ModuleEventServiceHandlerReporter {
    public final boolean a;
    public final C0365k9 b;
    public final P5 c;

    public Vc(boolean z, C0365k9 c0365k9, P5 p5) {
        this.a = z;
        this.b = c0365k9;
        this.c = p5;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final boolean isMain() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final void report(CounterReportApi counterReportApi) {
        P5 p5D = P5.d(this.c);
        p5D.d = counterReportApi.getType();
        p5D.e = counterReportApi.getCustomType();
        p5D.setName(counterReportApi.getName());
        String value = counterReportApi.getValue();
        if (value != null) {
            p5D.setValue(value);
        }
        byte[] valueBytes = counterReportApi.getValueBytes();
        if (valueBytes != null) {
            p5D.setValueBytes(valueBytes);
        }
        p5D.g = counterReportApi.getBytesTruncated();
        C0365k9 c0365k9 = this.b;
        c0365k9.a(p5D, Rk.a(c0365k9.c.b(p5D), p5D.i));
    }
}
