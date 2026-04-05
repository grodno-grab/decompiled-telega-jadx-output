package io.appmetrica.analytics.screenshot.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0766m {
    public final C0763j a;
    public final C0767n b;
    public final C0764k c;

    public C0766m(C0763j c0763j, C0767n c0767n, C0764k c0764k) {
        this.a = c0763j;
        this.b = c0767n;
        this.c = c0764k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C0766m.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.screenshot.impl.config.client.model.ClientSideScreenshotConfig");
        }
        C0766m c0766m = (C0766m) obj;
        return Intrinsics.areEqual(this.a, c0766m.a) && Intrinsics.areEqual(this.b, c0766m.b) && Intrinsics.areEqual(this.c, c0766m.c);
    }

    public final int hashCode() {
        C0763j c0763j = this.a;
        int iHashCode = (c0763j != null ? c0763j.hashCode() : 0) * 31;
        C0767n c0767n = this.b;
        int iHashCode2 = (iHashCode + (c0767n != null ? c0767n.hashCode() : 0)) * 31;
        C0764k c0764k = this.c;
        return iHashCode2 + (c0764k != null ? c0764k.hashCode() : 0);
    }

    public final String toString() {
        return "ClientSideScreenshotConfig(apiCaptorConfig=" + this.a + ", serviceCaptorConfig=" + this.b + ", contentObserverCaptorConfig=" + this.c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0766m(F f) {
        C0778z c0778zA = f.a();
        C0763j c0763j = c0778zA != null ? new C0763j(c0778zA) : null;
        H hC = f.c();
        C0767n c0767n = hC != null ? new C0767n(hC) : null;
        B b = f.b();
        this(c0763j, c0767n, b != null ? new C0764k(b) : null);
    }
}
