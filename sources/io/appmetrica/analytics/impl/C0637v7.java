package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0637v7 implements ProtobufConverter {
    public final BigDecimal a(C0261g8 c0261g8) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0261g8 fromModel(BigDecimal bigDecimal) {
        BigInteger bigInteger = AbstractC0687x7.a;
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC0687x7.a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC0687x7.b) >= 0) {
                Pair pair = TuplesKt.to(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i));
                C0662w7 c0662w7 = new C0662w7(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).intValue());
                C0261g8 c0261g8 = new C0261g8();
                c0261g8.a = c0662w7.a;
                c0261g8.b = c0662w7.b;
                return c0261g8;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i++;
        }
    }
}
