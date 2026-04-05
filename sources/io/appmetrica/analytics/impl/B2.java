package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public class B2 implements ExternalAttribution {
    public final A9 a;

    public B2(A9 a9) {
        this.a = a9;
    }

    @Override // io.appmetrica.analytics.ExternalAttribution
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.a);
    }

    public final String toString() {
        return "ExternalAttribution(type=`" + K9.a(this.a.a) + "`value=`" + new String(this.a.b, Charsets.UTF_8) + "`)";
    }
}
