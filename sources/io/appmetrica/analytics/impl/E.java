package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class E {
    public final AdRevenue a;
    public final boolean b;
    public final InterfaceC0579t c;
    public final Xm d;
    public final Um e;

    public E(AdRevenue adRevenue, boolean z, C0250fn c0250fn, PublicLogger publicLogger) {
        this.a = adRevenue;
        this.b = z;
        this.c = c0250fn;
        this.d = new Xm(100, "ad revenue strings", publicLogger);
        this.e = new Um(30720, "ad revenue payload", publicLogger);
    }

    public final Pair a() {
        Map linkedHashMap;
        C0554s c0554s = new C0554s();
        int length = 0;
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(this.a.adNetwork, new C0679x(c0554s)), TuplesKt.to(this.a.adPlacementId, new C0704y(c0554s)), TuplesKt.to(this.a.adPlacementName, new C0729z(c0554s)), TuplesKt.to(this.a.adUnitId, new A(c0554s)), TuplesKt.to(this.a.adUnitName, new B(c0554s)), TuplesKt.to(this.a.precision, new C(c0554s)), TuplesKt.to(this.a.currency.getCurrencyCode(), new D(c0554s))})) {
            String str = (String) pair.getFirst();
            Function1 function1 = (Function1) pair.getSecond();
            Xm xm = this.d;
            xm.getClass();
            String strA = xm.a(str);
            byte[] bArrStringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] bArrStringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(strA);
            function1.invoke(bArrStringToBytesForProtobuf2);
            length += bArrStringToBytesForProtobuf.length - bArrStringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) F.a.get(this.a.adType);
        c0554s.d = num != null ? num.intValue() : 0;
        r rVar = new r();
        BigDecimal bigDecimal = this.a.adRevenue;
        BigInteger bigInteger = AbstractC0687x7.a;
        int i = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC0687x7.a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC0687x7.b) >= 0) {
                break;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i++;
        }
        Pair pair2 = TuplesKt.to(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i));
        long jLongValue = ((Number) pair2.getFirst()).longValue();
        int iIntValue = ((Number) pair2.getSecond()).intValue();
        rVar.a = jLongValue;
        rVar.b = iIntValue;
        c0554s.b = rVar;
        Map<String, String> map = this.a.payload;
        InterfaceC0579t interfaceC0579t = this.c;
        if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String strB = AbstractC0264gb.b(interfaceC0579t.a(linkedHashMap));
        Um um = this.e;
        um.getClass();
        byte[] bArrStringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(um.a(strB));
        c0554s.k = bArrStringToBytesForProtobuf3;
        int length2 = (StringUtils.stringToBytesForProtobuf(strB).length - bArrStringToBytesForProtobuf3.length) + length;
        if (this.b) {
            c0554s.a = "autocollected".getBytes(Charsets.UTF_8);
        }
        return TuplesKt.to(MessageNano.toByteArray(c0554s), Integer.valueOf(length2));
    }
}
