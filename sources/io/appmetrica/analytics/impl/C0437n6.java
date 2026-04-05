package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0437n6 {
    public final C0108aa a;
    public final C0233f6 b;
    public final Context c;
    public final Z9 d;

    public C0437n6(Context context) {
        this(context, new C0108aa(), new C0233f6(), Z9.a(context));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:5|(5:(10:7|(2:10|(1:12)(1:36))|15|32|16|34|17|18|98|39)(1:13)|34|17|18|98)|(1:37)|15|32|16) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.C0647vh r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.c
            java.io.File r0 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getCrashesDirectory(r0)
            io.appmetrica.analytics.impl.f6 r1 = r6.b
            r1.getClass()
            if (r0 != 0) goto Lf
            goto Laf
        Lf:
            boolean r1 = r0.exists()
            if (r1 == 0) goto L27
            boolean r1 = r0.isDirectory()
            if (r1 == 0) goto L1c
            goto L2d
        L1c:
            boolean r1 = r0.delete()
            if (r1 == 0) goto Laf
            boolean r1 = r0.mkdir()
            goto L2b
        L27:
            boolean r1 = r0.mkdir()
        L2b:
            if (r1 == 0) goto Laf
        L2d:
            io.appmetrica.analytics.impl.Fh r1 = r7.e
            io.appmetrica.analytics.impl.Bf r1 = r1.a
            android.content.ContentValues r2 = r1.a
            java.lang.String r3 = "PROCESS_CFG_PROCESS_ID"
            java.lang.Integer r2 = r2.getAsInteger(r3)
            android.content.ContentValues r1 = r1.a
            java.lang.String r3 = "PROCESS_CFG_PROCESS_SESSION_ID"
            java.lang.String r1 = r1.getAsString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "-"
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            io.appmetrica.analytics.impl.Z9 r2 = r6.d
            io.appmetrica.analytics.impl.x9 r2 = r2.b(r1)
            java.util.concurrent.locks.ReentrantLock r3 = r2.a     // Catch: java.lang.Throwable -> La3
            r3.lock()     // Catch: java.lang.Throwable -> La3
            io.appmetrica.analytics.impl.Y9 r3 = r2.b     // Catch: java.lang.Throwable -> La3
            r3.a()     // Catch: java.lang.Throwable -> La3
            io.appmetrica.analytics.impl.aa r3 = r6.a     // Catch: java.lang.Throwable -> La3
            r3.getClass()     // Catch: java.lang.Throwable -> La3
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> La3
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> La3
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> La3
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> La3
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> La3
            r5.<init>(r3)     // Catch: java.lang.Throwable -> La3
            r4.<init>(r5)     // Catch: java.lang.Throwable -> La3
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La3
            io.appmetrica.analytics.impl.jb r3 = new io.appmetrica.analytics.impl.jb     // Catch: java.lang.Throwable -> La4
            io.appmetrica.analytics.impl.P5 r4 = r7.a     // Catch: java.lang.Throwable -> La4
            io.appmetrica.analytics.impl.Fh r5 = r7.e     // Catch: java.lang.Throwable -> La4
            java.util.HashMap r7 = r7.d     // Catch: java.lang.Throwable -> La4
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> La4
            java.lang.String r7 = r3.k()     // Catch: java.lang.Throwable -> La4
            r0.write(r7)     // Catch: java.lang.Throwable -> La4
            io.appmetrica.analytics.impl.lo.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.Z9 r7 = r6.d
            monitor-enter(r7)
            java.util.HashMap r0 = r7.b     // Catch: java.lang.Throwable -> La0
            r0.remove(r1)     // Catch: java.lang.Throwable -> La0
            monitor-exit(r7)
            goto Laf
        La0:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        La3:
            r0 = 0
        La4:
            io.appmetrica.analytics.impl.lo.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.Z9 r7 = r6.d
            r7.a(r1)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0437n6.a(io.appmetrica.analytics.impl.vh):void");
    }

    public C0437n6(Context context, C0108aa c0108aa, C0233f6 c0233f6, Z9 z9) {
        this.c = context;
        this.a = c0108aa;
        this.b = c0233f6;
        this.d = z9;
    }
}
