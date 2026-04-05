package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0468oc implements InterfaceC0372kg {
    public final /* synthetic */ C0493pc a;

    public C0468oc(C0493pc c0493pc) {
        this.a = c0493pc;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0372kg
    public final void a(C0447ng c0447ng) {
        if (c0447ng == null) {
            return;
        }
        P5 p5 = new P5("", "", 0);
        p5.setValueBytes(c0447ng.a());
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        p5.d = 4097;
        this.a.a(p5);
    }
}
