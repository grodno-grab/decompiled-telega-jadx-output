package io.appmetrica.analytics.impl;

import android.util.Base64;
import android.util.Pair;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class M3 extends P5 {
    public HashMap q;
    public Xm r;
    public Um s;
    public Um t;
    public Z2 u;
    public Xm v;

    public M3(PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
    }

    public static P5 b(String str, String str2) {
        P5 p5 = new P5("", 0);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        p5.d = 5376;
        p5.a(str, str2);
        return p5;
    }

    public static P5 n() {
        P5 p5 = new P5("", 0);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        p5.d = 5632;
        return p5;
    }

    public static P5 o() {
        P5 p5 = new P5("", 0);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        p5.d = 40961;
        return p5;
    }

    public final void a(String str, String str2, L3 l3) {
        if (StringUtils.equalsNullSafety(str, str2)) {
            this.q.remove(l3);
        } else {
            this.q.put(l3, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        }
        Iterator it = this.q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.g = iIntValue;
    }

    @Override // io.appmetrica.analytics.impl.P5
    public final void c(String str) {
        Xm xm = this.v;
        xm.getClass();
        this.h = xm.a(str);
    }

    public final String d(String str) {
        Xm xm = this.r;
        xm.getClass();
        String strA = xm.a(str);
        a(str, strA, L3.NAME);
        return strA;
    }

    public final String e(String str) {
        Um um = this.s;
        um.getClass();
        String strA = um.a(str);
        a(str, strA, L3.VALUE);
        return strA;
    }

    public final M3 f(String str) {
        Um um = this.t;
        um.getClass();
        String strA = um.a(str);
        a(str, strA, L3.VALUE);
        this.b = strA;
        return this;
    }

    public final HashMap<L3, Integer> p() {
        return this.q;
    }

    @Override // io.appmetrica.analytics.impl.P5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setName(String str) {
        this.a = d(str);
    }

    @Override // io.appmetrica.analytics.impl.P5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValue(String str) {
        this.b = e(str);
    }

    @Override // io.appmetrica.analytics.impl.P5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValueBytes(byte[] bArr) {
        a(bArr);
    }

    public M3(String str, int i, PublicLogger publicLogger) {
        this("", str, i, publicLogger);
    }

    public M3(String str, String str2, int i, PublicLogger publicLogger) {
        this(str, str2, i, 0, publicLogger);
    }

    public final M3 a(HashMap<L3, Integer> map) {
        this.q = map;
        return this;
    }

    public M3(String str, String str2, int i, int i2, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        this.b = e(str);
        this.a = d(str2);
        setType(i);
        setCustomType(i2);
    }

    public final void a(PublicLogger publicLogger) {
        this.r = new Xm(1000, "event name", publicLogger);
        this.s = new Um(245760, "event value", publicLogger);
        this.t = new Um(1024000, "event extended value", publicLogger);
        this.u = new Z2(245760, "event value bytes", publicLogger);
        this.v = new Xm(200, "user profile id", publicLogger);
    }

    public final void a(byte[] bArr) {
        Z2 z2 = this.u;
        z2.getClass();
        byte[] bArrA = z2.a(bArr);
        L3 l3 = L3.VALUE;
        if (bArr.length != bArrA.length) {
            this.q.put(l3, Integer.valueOf(bArr.length - bArrA.length));
        } else {
            this.q.remove(l3);
        }
        Iterator it = this.q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.g = iIntValue;
        super.setValueBytes(bArrA);
    }

    public static P5 a(C0328io c0328io) {
        P5 p5O = o();
        p5O.setValue(new String(Base64.encode(MessageNano.toByteArray(c0328io), 0)));
        return p5O;
    }

    public static M3 a(PublicLogger publicLogger, Oi oi) {
        int length;
        M3 m3 = new M3(publicLogger);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        m3.d = 40976;
        Mi mi = new Mi();
        mi.b = oi.a.currency.getCurrencyCode().getBytes();
        mi.f = oi.a.priceMicros;
        mi.c = StringUtils.stringToBytesForProtobuf(new Xm(200, "revenue productID", oi.e).a(oi.a.productID));
        mi.a = ((Integer) WrapUtils.getOrDefault(oi.a.quantity, 1)).intValue();
        Um um = oi.b;
        String str = oi.a.payload;
        um.getClass();
        mi.d = StringUtils.stringToBytesForProtobuf(um.a(str));
        if (lo.a(oi.a.receipt)) {
            Hi hi = new Hi();
            String str2 = (String) oi.c.a(oi.a.receipt.data);
            length = !StringUtils.equalsNullSafety(oi.a.receipt.data, str2) ? oi.a.receipt.data.length() : 0;
            String str3 = (String) oi.d.a(oi.a.receipt.signature);
            hi.a = StringUtils.stringToBytesForProtobuf(str2);
            hi.b = StringUtils.stringToBytesForProtobuf(str3);
            mi.e = hi;
        } else {
            length = 0;
        }
        Pair pair = new Pair(MessageNano.toByteArray(mi), Integer.valueOf(length));
        m3.b = m3.e(new String(Base64.encode((byte[]) pair.first, 0)));
        m3.g = ((Integer) pair.second).intValue();
        return m3;
    }

    public M3(byte[] bArr, String str, int i, PublicLogger publicLogger) {
        this.q = new HashMap();
        a(publicLogger);
        a(bArr);
        this.a = d(str);
        setType(i);
    }

    public static M3 a(PublicLogger publicLogger, E e) {
        M3 m3 = new M3(publicLogger);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        m3.d = 40977;
        kotlin.Pair pairA = e.a();
        m3.b = m3.e(new String(Base64.encode((byte[]) pairA.getFirst(), 0)));
        m3.g = ((Integer) pairA.getSecond()).intValue();
        return m3;
    }
}
