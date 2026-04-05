package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0575sk implements Ic {
    public static final boolean a(SQLiteDatabase sQLiteDatabase) {
        return true;
    }

    public static void b(Context context) {
        Y6 y6;
        C0550rk c0550rk = new C0550rk();
        C0526qk c0526qk = new C0526qk();
        C0327in c0327in = new C0327in(c0526qk, c0526qk, new C0491pa(false), new InterfaceC0353jn() { // from class: io.appmetrica.analytics.impl.sk$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.InterfaceC0353jn
            public final boolean a(SQLiteDatabase sQLiteDatabase) {
                return C0575sk.a(sQLiteDatabase);
            }
        });
        C0725yk c0725ykB = C0441na.I.B();
        synchronized (c0725ykB) {
            C0105a7 c0105a7 = c0725ykB.a;
            y6 = new Y6(context, new Z6(c0105a7.a, c0105a7.b, false).a(context, c0550rk), c0327in, PublicLogger.getAnonymousInstance());
        }
        byte[] bArr = new S2(new C0527ql(y6), "binary_data").get("auto_inapp_collecting_info_data");
        if (bArr != null) {
            C0441na.I.B().c(context).insert("auto_inapp_collecting_info_data", bArr);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(Context context) {
        Rm rm = (Rm) Pm.a(C0352jm.class);
        ProtobufStateStorage<Object> protobufStateStorageA = rm.a(context, rm.b(context));
        C0352jm c0352jm = (C0352jm) protobufStateStorageA.read();
        C0326im c0326imA = c0352jm.a(c0352jm.m);
        c0326imA.o = 0L;
        protobufStateStorageA.save(new C0352jm(c0326imA));
        b(context);
    }
}
