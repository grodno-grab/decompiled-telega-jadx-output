package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0157c7 implements Converter {
    public final C0131b7 a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0157c7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final byte[] a(C0183d7 c0183d7) {
        return MessageNano.toByteArray(this.a.fromModel(c0183d7));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((C0183d7) obj));
    }

    public C0157c7(C0131b7 c0131b7) {
        this.a = c0131b7;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f A[Catch: InvalidProtocolBufferNanoException -> 0x0015, TRY_LEAVE, TryCatch #0 {InvalidProtocolBufferNanoException -> 0x0015, blocks: (B:3:0x0002, B:5:0x000f), top: B:10:0x0002 }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0183d7 toModel(byte[] r2) {
        /*
            r1 = this;
            if (r2 == 0) goto Lf
            io.appmetrica.analytics.impl.m7 r0 = new io.appmetrica.analytics.impl.m7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r0.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.protobuf.nano.MessageNano r2 = io.appmetrica.analytics.protobuf.nano.MessageNano.mergeFrom(r0, r2)     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.impl.m7 r2 = (io.appmetrica.analytics.impl.C0413m7) r2     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            if (r2 != 0) goto L1a
        Lf:
            io.appmetrica.analytics.impl.m7 r2 = new io.appmetrica.analytics.impl.m7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r2.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            goto L1a
        L15:
            io.appmetrica.analytics.impl.m7 r2 = new io.appmetrica.analytics.impl.m7
            r2.<init>()
        L1a:
            io.appmetrica.analytics.impl.b7 r0 = r1.a
            io.appmetrica.analytics.impl.d7 r2 = r0.toModel(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0157c7.toModel(byte[]):io.appmetrica.analytics.impl.d7");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0157c7(C0131b7 c0131b7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            c0131b7 = new C0131b7(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this(c0131b7);
    }
}
