package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Gj implements Qa {
    public final /* synthetic */ String a;
    public final /* synthetic */ byte[] b;

    public Gj(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Ra ra) {
        ra.setSessionExtra(this.a, this.b);
    }
}
