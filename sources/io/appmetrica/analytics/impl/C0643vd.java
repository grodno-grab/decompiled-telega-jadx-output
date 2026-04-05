package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0643vd {
    public final Context a;
    public final Ka b;
    public final C0689x9 c;
    public final Ae d;
    public final po e;
    public volatile IdentifiersResult f;

    public C0643vd(Context context, Ka ka) {
        this(context, ka, AbstractC0668wd.a(context), new Ae(context), new po());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:10:0x0019, B:12:0x0029, B:14:0x002f, B:17:0x003d, B:19:0x0057, B:20:0x0065, B:22:0x0070), top: B:34:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult a() {
        /*
            r5 = this;
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f
            if (r0 == 0) goto L18
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r1 = r0.status
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK
            if (r1 != r2) goto L18
            io.appmetrica.analytics.impl.po r1 = r5.e
            java.lang.String r2 = r0.id
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.po.a(r2)
            if (r1 == 0) goto L18
            return r0
        L18:
            r1 = 0
            io.appmetrica.analytics.impl.x9 r2 = r5.c     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.locks.ReentrantLock r3 = r2.a     // Catch: java.lang.Throwable -> L7a
            r3.lock()     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.Y9 r2 = r2.b     // Catch: java.lang.Throwable -> L7a
            r2.a()     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L3d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = r0.status     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7a
            if (r2 != r3) goto L3d
            io.appmetrica.analytics.impl.po r2 = r5.e     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = r0.id     // Catch: java.lang.Throwable -> L7a
            r2.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r2 = io.appmetrica.analytics.impl.po.a(r3)     // Catch: java.lang.Throwable -> L7a
            if (r2 == 0) goto L3d
            goto L7a
        L3d:
            io.appmetrica.analytics.impl.Ae r2 = r5.d     // Catch: java.lang.Throwable -> L7a
            android.content.Context r2 = r2.a     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = "uuid.dat"
            java.io.File r2 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getFileFromSdkStorage(r2, r3)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = io.appmetrica.analytics.impl.Ja.a(r2)     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.po r3 = r5.e     // Catch: java.lang.Throwable -> L7a
            r3.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r3 = io.appmetrica.analytics.impl.po.a(r2)     // Catch: java.lang.Throwable -> L7a
            if (r3 != 0) goto L65
            io.appmetrica.analytics.impl.Ka r2 = r5.b     // Catch: java.lang.Throwable -> L7a
            android.content.Context r3 = r5.a     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r2.a(r3)     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.Ae r3 = r5.d     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r3.a(r2)     // Catch: java.lang.Throwable -> L7a
        L65:
            io.appmetrica.analytics.impl.po r3 = r5.e     // Catch: java.lang.Throwable -> L7a
            r3.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r3 = io.appmetrica.analytics.impl.po.a(r2)     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L7a
            io.appmetrica.analytics.internal.IdentifiersResult r3 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r4 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7a
            r3.<init>(r2, r4, r1)     // Catch: java.lang.Throwable -> L7a
            r5.f = r3     // Catch: java.lang.Throwable -> L79
        L79:
            r0 = r3
        L7a:
            io.appmetrica.analytics.impl.x9 r2 = r5.c
            io.appmetrica.analytics.impl.Y9 r3 = r2.b
            r3.b()
            java.util.concurrent.locks.ReentrantLock r2 = r2.a
            r2.unlock()
            if (r0 == 0) goto L89
            goto L92
        L89:
            io.appmetrica.analytics.internal.IdentifiersResult r0 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r3 = "Uuid must be obtained via async API AppMetrica#requestStartupParams(Context, StartupParamsCallback, List<String>)"
            r0.<init>(r1, r2, r3)
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0643vd.a():io.appmetrica.analytics.internal.IdentifiersResult");
    }

    public C0643vd(Context context, Ka ka, C0689x9 c0689x9, Ae ae, po poVar) {
        this.a = context;
        this.b = ka;
        this.c = c0689x9;
        this.d = ae;
        this.e = poVar;
        try {
            c0689x9.a();
            ae.a();
            c0689x9.b();
        } catch (Throwable unused) {
            this.c.b();
        }
    }
}
