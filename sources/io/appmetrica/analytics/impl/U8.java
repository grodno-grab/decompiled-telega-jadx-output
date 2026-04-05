package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class U8 {
    public static final Map h;
    public static final U8 i;
    public final InterfaceC0693xd a;
    public final to b;
    public final InterfaceC0713y8 c;
    public final InterfaceC0589t9 d;
    public final Vb e;
    public final Ud f;
    public final N9 g;

    static {
        HashMap map = new HashMap();
        map.put(EnumC0186da.FIRST_OCCURRENCE, 1);
        map.put(EnumC0186da.NON_FIRST_OCCURENCE, 0);
        map.put(EnumC0186da.UNKNOWN, -1);
        h = Collections.unmodifiableMap(map);
        i = new U8(new Ri(), new Zm(), new C0164ce(), new Qi(), new C0340ja(), new C0366ka(), new C0315ia());
    }

    public U8(T8 t8) {
        this(t8.a, t8.b, t8.c, t8.d, t8.e, t8.f, t8.g);
    }

    public final C0210e9 a(N8 n8, C0373kh c0373kh) {
        C0210e9 c0210e9 = new C0210e9();
        C0185d9 c0185d9A = this.f.a(n8.l, n8.m);
        Z8 z8A = this.e.a(n8.g);
        if (c0185d9A != null) {
            c0210e9.g = c0185d9A;
        }
        if (z8A != null) {
            c0210e9.f = z8A;
        }
        String strA = this.a.a(n8.a);
        if (strA != null) {
            c0210e9.d = strA;
        }
        c0210e9.e = this.b.a(n8, c0373kh);
        String str = n8.j;
        if (str != null) {
            c0210e9.h = str;
        }
        Integer numA = this.d.a(n8);
        if (numA != null) {
            c0210e9.c = numA.intValue();
        }
        Long l = n8.c;
        if (l != null) {
            c0210e9.a = l.longValue();
        }
        Long l2 = n8.d;
        if (l2 != null) {
            c0210e9.n = l2.longValue();
        }
        Long l3 = n8.e;
        if (l3 != null) {
            c0210e9.o = l3.longValue();
        }
        Long l4 = n8.f;
        if (l4 != null) {
            c0210e9.b = l4.longValue();
        }
        Integer num = n8.k;
        if (num != null) {
            c0210e9.i = num.intValue();
        }
        c0210e9.j = this.c.a(n8.o);
        C0312i7 c0312i7 = n8.g;
        c0210e9.k = c0312i7 != null ? new C0285h6().a(c0312i7.a) : -1;
        String str2 = n8.n;
        if (str2 != null) {
            c0210e9.l = str2.getBytes();
        }
        EnumC0186da enumC0186da = n8.p;
        Integer num2 = enumC0186da != null ? (Integer) h.get(enumC0186da) : null;
        if (num2 != null) {
            c0210e9.m = num2.intValue();
        }
        EnumC0415m9 enumC0415m9 = n8.q;
        if (enumC0415m9 != null) {
            int iOrdinal = enumC0415m9.ordinal();
            if (iOrdinal == 0) {
                c0210e9.p = 0;
            } else if (iOrdinal == 1) {
                c0210e9.p = 1;
            } else if (iOrdinal == 2) {
                c0210e9.p = 2;
            }
        }
        Boolean bool = n8.r;
        if (bool != null) {
            c0210e9.q = bool.booleanValue();
        }
        if (n8.s != null) {
            c0210e9.r = r6.intValue();
        }
        c0210e9.s = ((C0315ia) this.g).a(n8.t);
        return c0210e9;
    }

    public U8(InterfaceC0693xd interfaceC0693xd, to toVar, InterfaceC0713y8 interfaceC0713y8, InterfaceC0589t9 interfaceC0589t9, Vb vb, Ud ud, N9 n9) {
        this.a = interfaceC0693xd;
        this.b = toVar;
        this.c = interfaceC0713y8;
        this.d = interfaceC0589t9;
        this.e = vb;
        this.f = ud;
        this.g = n9;
    }

    public static T8 a() {
        return new T8(i);
    }
}
