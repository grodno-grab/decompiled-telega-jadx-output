package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0609u4 implements InterfaceC0231f4 {
    public final Context a;
    public final C0684x4 b;
    public final ResultReceiver c;

    public C0609u4(Context context, C0684x4 c0684x4, C0485p4 c0485p4) {
        this.a = context;
        this.b = c0684x4;
        this.c = c0485p4.c;
        c0684x4.a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231f4
    public final void a(P5 p5, C0485p4 c0485p4) {
        this.b.a(c0485p4.b);
        this.b.a(p5, this);
    }

    public final C0684x4 b() {
        return this.b;
    }

    public final Context c() {
        return this.a;
    }

    public final ResultReceiver d() {
        return this.c;
    }

    public final void a(S3 s3) {
        B6.a(this.c, s3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231f4
    public final void a() {
        this.b.b(this);
    }
}
