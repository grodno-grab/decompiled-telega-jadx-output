package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Ej implements Qa {
    public final /* synthetic */ Tj a;

    public Ej(Tj tj) {
        this.a = tj;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        Sj sjA = ((C0214ed) this.a).a();
        if (sjA != null) {
            ra.reportEvent(sjA.a, sjA.b);
        }
    }
}
