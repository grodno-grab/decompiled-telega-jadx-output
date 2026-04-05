package io.appmetrica.analytics.impl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0379kn implements InterfaceC0353jn {
    public final HashMap a;

    public C0379kn(String str, HashMap<String, List<String>> map) {
        this.a = map;
    }

    public final HashMap<String, List<String>> a() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0353jn
    public final boolean a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean zEquals = true;
            for (Map.Entry entry : this.a.entrySet()) {
                try {
                    Cursor cursorQuery = sQLiteDatabase.query((String) entry.getKey(), null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        lo.a(cursorQuery);
                        return false;
                    }
                    List list = (List) entry.getValue();
                    List listAsList = Arrays.asList(cursorQuery.getColumnNames());
                    Collections.sort(listAsList);
                    zEquals &= list.equals(listAsList);
                    lo.a(cursorQuery);
                } catch (Throwable th) {
                    lo.a((Cursor) null);
                    throw th;
                }
            }
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }
}
