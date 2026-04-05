package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Oj implements Qa {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public Oj(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.reportEvent(this.a, this.b);
    }
}
