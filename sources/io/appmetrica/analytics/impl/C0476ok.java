package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0476ok implements Ic {
    public final wo a;
    public final String b = "startup_state";
    public final AESEncrypter c;

    public C0476ok(wo woVar) {
        this.a = woVar;
        C0097a c0097a = new C0097a(C0441na.k().g());
        this.c = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c0097a.b(), c0097a.a());
    }

    public static void a(wo woVar, C0326im c0326im, Ab ab) {
        String strOptStringOrNull;
        synchronized (woVar) {
            strOptStringOrNull = JsonUtils.optStringOrNull(woVar.a.a(), "device_id");
        }
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            if (!TextUtils.isEmpty(ab.d)) {
                woVar.a(ab.d);
            }
            if (!TextUtils.isEmpty(ab.e)) {
                woVar.b(ab.e);
            }
            if (TextUtils.isEmpty(ab.a)) {
                return;
            }
            c0326im.a = ab.a;
        }
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(Context context) {
        SQLiteDatabase readableDatabase = C0441na.I.B().f(context).getReadableDatabase();
        if (readableDatabase != null) {
            try {
                Ab abA = a(readableDatabase);
                C0326im c0326im = new C0326im(new C0385l4(new C0334j4()));
                if (abA != null) {
                    a(this.a, c0326im, abA);
                    c0326im.p = abA.c;
                    c0326im.r = abA.b;
                }
                C0352jm c0352jm = new C0352jm(c0326im);
                Rm rm = (Rm) Pm.a(C0352jm.class);
                rm.a(context, rm.b(context)).save(c0352jm);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004d, blocks: (B:5:0x001c, B:7:0x0023, B:9:0x0029, B:13:0x0048), top: B:21:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.Ab a(android.database.sqlite.SQLiteDatabase r11) {
        /*
            r10 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r3 = "binary_data"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L4c
            java.lang.String r5 = "data_key = ?"
            java.lang.String r2 = r10.b     // Catch: java.lang.Throwable -> L4c
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L4c
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4c
            if (r11 == 0) goto L46
            int r2 = r11.getCount()     // Catch: java.lang.Throwable -> L4d
            r3 = 1
            if (r2 != r3) goto L46
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L46
            int r0 = r11.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L4d
            byte[] r0 = r11.getBlob(r0)     // Catch: java.lang.Throwable -> L4d
            io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter r2 = r10.c     // Catch: java.lang.Throwable -> L4d
            byte[] r0 = r2.decrypt(r0)     // Catch: java.lang.Throwable -> L4d
            io.appmetrica.analytics.impl.Ab r2 = new io.appmetrica.analytics.impl.Ab     // Catch: java.lang.Throwable -> L4d
            r2.<init>()     // Catch: java.lang.Throwable -> L4d
            io.appmetrica.analytics.protobuf.nano.MessageNano r0 = io.appmetrica.analytics.protobuf.nano.MessageNano.mergeFrom(r2, r0)     // Catch: java.lang.Throwable -> L4d
            io.appmetrica.analytics.impl.Ab r0 = (io.appmetrica.analytics.impl.Ab) r0     // Catch: java.lang.Throwable -> L4d
            io.appmetrica.analytics.coreutils.internal.io.CloseableUtilsKt.closeSafely(r11)
            return r0
        L46:
            if (r11 == 0) goto L4d
            r11.getCount()     // Catch: java.lang.Throwable -> L4d
            goto L4d
        L4c:
            r11 = r1
        L4d:
            io.appmetrica.analytics.coreutils.internal.io.CloseableUtilsKt.closeSafely(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0476ok.a(android.database.sqlite.SQLiteDatabase):io.appmetrica.analytics.impl.Ab");
    }
}
