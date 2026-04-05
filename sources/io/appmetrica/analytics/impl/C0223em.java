package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0223em {
    public final ProtobufStateStorage a;
    public final wo b;

    public C0223em(ProtobufStateStorage protobufStateStorage, wo woVar) {
        this.a = protobufStateStorage;
        this.b = woVar;
    }

    public C0223em(Context context) {
        this(((Rm) Pm.a(C0352jm.class)).create(context), C0441na.k().D().a());
    }
}
