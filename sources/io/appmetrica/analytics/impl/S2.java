package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: classes4.dex */
public final class S2 implements IBinaryDataHelper {
    public final InterfaceC0711y6 a;
    public final String b;

    public S2(InterfaceC0711y6 interfaceC0711y6, String str) {
        this.a = interfaceC0711y6;
        this.b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x001c, B:9:0x0023, B:11:0x0029, B:15:0x003f), top: B:27:0x001c }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] get(java.lang.String r11) {
        /*
            r10 = this;
            r0 = 0
            io.appmetrica.analytics.impl.y6 r1 = r10.a     // Catch: java.lang.Throwable -> L45
            android.database.sqlite.SQLiteDatabase r1 = r1.a()     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L43
            java.lang.String r3 = r10.b     // Catch: java.lang.Throwable -> L43
            java.lang.String r5 = "data_key = ?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L43
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            r2 = r1
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L43
            if (r11 == 0) goto L3d
            int r2 = r11.getCount()     // Catch: java.lang.Throwable -> L47
            r3 = 1
            if (r2 != r3) goto L3d
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L3d
            java.lang.String r2 = "value"
            int r2 = r11.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L47
            byte[] r0 = r11.getBlob(r2)     // Catch: java.lang.Throwable -> L47
            io.appmetrica.analytics.impl.lo.a(r11)
            io.appmetrica.analytics.impl.y6 r11 = r10.a
            r11.a(r1)
            return r0
        L3d:
            if (r11 == 0) goto L47
            r11.getCount()     // Catch: java.lang.Throwable -> L47
            goto L47
        L43:
            r11 = r0
            goto L47
        L45:
            r11 = r0
            r1 = r11
        L47:
            io.appmetrica.analytics.impl.lo.a(r11)
            io.appmetrica.analytics.impl.y6 r11 = r10.a
            r11.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.S2.get(java.lang.String):byte[]");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void insert(String str, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseA;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseA.insertWithOnConflict(this.b, null, contentValues, 5);
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseA;
                    sQLiteDatabaseA = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        this.a.a(sQLiteDatabaseA);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void remove(String str) {
        SQLiteDatabase sQLiteDatabaseA;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseA.delete(this.b, "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseA = null;
        }
        this.a.a(sQLiteDatabaseA);
    }
}
