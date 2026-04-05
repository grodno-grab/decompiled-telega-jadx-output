package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.ArrayList;
import java.util.Iterator;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes4.dex */
public final class K6 extends InterruptionSafeThread {
    public final X4 a;
    public final /* synthetic */ L6 b;

    public K6(L6 l6, X4 x4) {
        this.b = l6;
        this.a = x4;
    }

    public final synchronized void a(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = (ContentValues) it.next();
                this.b.getClass();
                Integer asInteger = contentValues.getAsInteger(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
                asInteger.intValue();
                arrayList2.add(asInteger);
            }
            Iterator it2 = this.b.j.iterator();
            while (it2.hasNext()) {
                ((S8) it2.next()).a(arrayList2);
            }
            ((C0361k5) this.a.p).e();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList<ContentValues> arrayList;
        int iA;
        while (isRunning()) {
            try {
                synchronized (this) {
                    try {
                        if (L6.a(this.b)) {
                            wait();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
                stopRunning();
            }
            synchronized (this.b.e) {
                arrayList = new ArrayList(this.b.f);
                this.b.f.clear();
            }
            L6 l6 = this.b;
            l6.getClass();
            if (!arrayList.isEmpty()) {
                long j = ((C0373kh) l6.h.k.a()).v;
                l6.b.lock();
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase writableDatabase = l6.c.getWritableDatabase();
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.beginTransaction();
                            for (ContentValues contentValues : arrayList) {
                                writableDatabase.insertOrThrow("events", null, contentValues);
                                l6.i.incrementAndGet();
                                l6.a(contentValues, "Event saved to db");
                            }
                            if (l6.i.get() > j) {
                                iA = l6.a(writableDatabase);
                                l6.i.addAndGet(-iA);
                            } else {
                                iA = 0;
                            }
                            writableDatabase.setTransactionSuccessful();
                            if (iA != 0) {
                                Iterator it = l6.j.iterator();
                                while (it.hasNext()) {
                                    ((S8) it.next()).a();
                                }
                            }
                        } catch (Throwable unused2) {
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        }
                    }
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                }
                l6.b.unlock();
            }
            a(arrayList);
        }
    }
}
