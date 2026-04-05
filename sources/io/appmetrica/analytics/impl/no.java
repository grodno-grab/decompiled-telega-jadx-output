package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: loaded from: classes4.dex */
public final class no implements Ka {
    @Override // io.appmetrica.analytics.impl.Ka
    public final String a(Context context) {
        C0352jm c0352jm;
        try {
            Qm qmA = Pm.a(C0352jm.class);
            if (qmA != null) {
                Rm rm = (Rm) qmA;
                ProtobufStateStorage<Object> protobufStateStorageA = rm.a(context, rm.a(context));
                if (protobufStateStorageA != null && (c0352jm = (C0352jm) protobufStateStorageA.read()) != null) {
                    return c0352jm.a;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
