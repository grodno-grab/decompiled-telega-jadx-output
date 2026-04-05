package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0527ql implements InterfaceC0711y6 {
    public final Y6 a;

    public C0527ql(Y6 y6) {
        this.a = y6;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0711y6
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0711y6
    public final SQLiteDatabase a() {
        try {
            return this.a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }
}
