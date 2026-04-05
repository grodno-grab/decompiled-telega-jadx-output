package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0501pk implements Ic {
    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(Context context) {
        Rm rm = (Rm) Pm.a(C0352jm.class);
        ProtobufStateStorage<Object> protobufStateStorageA = rm.a(context, rm.b(context));
        C0352jm c0352jm = (C0352jm) protobufStateStorageA.read();
        C0326im c0326imA = c0352jm.a(c0352jm.m);
        c0326imA.o = 0L;
        protobufStateStorageA.save(new C0352jm(c0326imA));
    }
}
