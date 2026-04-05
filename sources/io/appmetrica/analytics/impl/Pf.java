package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Pf {
    public static final Map a;
    public static final SparseArray b;
    public static final Map c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        Vk vk = Vk.FOREGROUND;
        map.put(vk, 0);
        Vk vk2 = Vk.BACKGROUND;
        map.put(vk2, 1);
        a = Collections.unmodifiableMap(map);
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, vk);
        sparseArray.put(1, vk2);
        b = sparseArray;
        HashMap map2 = new HashMap();
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_INIT;
        map2.put(enumC0135bb, 1);
        EnumC0135bb enumC0135bb2 = EnumC0135bb.EVENT_TYPE_REGULAR;
        map2.put(enumC0135bb2, 4);
        EnumC0135bb enumC0135bb3 = EnumC0135bb.EVENT_TYPE_SEND_REFERRER;
        map2.put(enumC0135bb3, 5);
        EnumC0135bb enumC0135bb4 = EnumC0135bb.EVENT_TYPE_ALIVE;
        map2.put(enumC0135bb4, 7);
        EnumC0135bb enumC0135bb5 = EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(enumC0135bb5, 26);
        EnumC0135bb enumC0135bb6 = EnumC0135bb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC0135bb6, 26);
        EnumC0135bb enumC0135bb7 = EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC0135bb7, 26);
        EnumC0135bb enumC0135bb8 = EnumC0135bb.EVENT_TYPE_ANR;
        map2.put(enumC0135bb8, 25);
        EnumC0135bb enumC0135bb9 = EnumC0135bb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC0135bb9, 26);
        EnumC0135bb enumC0135bb10 = EnumC0135bb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC0135bb10, 26);
        EnumC0135bb enumC0135bb11 = EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(enumC0135bb11, 27);
        EnumC0135bb enumC0135bb12 = EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(enumC0135bb12, 27);
        EnumC0135bb enumC0135bb13 = EnumC0135bb.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(enumC0135bb13, 13);
        EnumC0135bb enumC0135bb14 = EnumC0135bb.EVENT_TYPE_START;
        map2.put(enumC0135bb14, 2);
        EnumC0135bb enumC0135bb15 = EnumC0135bb.EVENT_TYPE_APP_OPEN;
        map2.put(enumC0135bb15, 16);
        EnumC0135bb enumC0135bb16 = EnumC0135bb.EVENT_TYPE_APP_UPDATE;
        map2.put(enumC0135bb16, 17);
        EnumC0135bb enumC0135bb17 = EnumC0135bb.EVENT_TYPE_PERMISSIONS;
        map2.put(enumC0135bb17, 18);
        EnumC0135bb enumC0135bb18 = EnumC0135bb.EVENT_TYPE_APP_FEATURES;
        map2.put(enumC0135bb18, 19);
        EnumC0135bb enumC0135bb19 = EnumC0135bb.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(enumC0135bb19, 20);
        EnumC0135bb enumC0135bb20 = EnumC0135bb.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(enumC0135bb20, 21);
        EnumC0135bb enumC0135bb21 = EnumC0135bb.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(enumC0135bb21, 40);
        EnumC0135bb enumC0135bb22 = EnumC0135bb.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(enumC0135bb22, 35);
        map2.put(EnumC0135bb.EVENT_TYPE_CLEANUP, 29);
        EnumC0135bb enumC0135bb23 = EnumC0135bb.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(enumC0135bb23, 38);
        EnumC0135bb enumC0135bb24 = EnumC0135bb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION;
        map2.put(enumC0135bb24, 42);
        c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        C0663w8 c0663w8 = new C0663w8();
        C8 c8 = new C8(new H8());
        C0688x8 c0688x8 = new C0688x8();
        C0153c3 c0153c3 = new C0153c3(new H8());
        Pn pn = new Pn(new H8());
        Lf lf = new Lf();
        T8 t8A = U8.a();
        t8A.b = lf;
        t8A.c = lf;
        U8 u8 = new U8(t8A);
        T8 t8A2 = U8.a();
        t8A2.b = c8;
        U8 u82 = new U8(t8A2);
        T8 t8A3 = U8.a();
        t8A3.b = c0153c3;
        U8 u83 = new U8(t8A3);
        T8 t8A4 = U8.a();
        t8A4.b = pn;
        U8 u84 = new U8(t8A4);
        T8 t8A5 = U8.a();
        t8A5.a = c0663w8;
        U8 u85 = new U8(t8A5);
        T8 t8A6 = U8.a();
        t8A6.b = new uo(new C8());
        U8 u86 = new U8(t8A6);
        map3.put(enumC0135bb2, u82);
        T8 t8A7 = U8.a();
        t8A7.b = new Nf();
        map3.put(enumC0135bb3, new U8(t8A7));
        T8 t8A8 = U8.a();
        t8A8.a = c0663w8;
        t8A8.b = c0688x8;
        t8A8.e = new W7();
        t8A8.f = new X7();
        map3.put(enumC0135bb4, new U8(t8A8));
        map3.put(enumC0135bb9, u8);
        map3.put(enumC0135bb10, u8);
        map3.put(enumC0135bb11, u83);
        map3.put(enumC0135bb12, u83);
        map3.put(enumC0135bb5, u83);
        map3.put(enumC0135bb6, u83);
        map3.put(enumC0135bb7, u83);
        map3.put(enumC0135bb8, u83);
        T8 t8A9 = U8.a();
        t8A9.a = new C0663w8();
        t8A9.b = c0153c3;
        map3.put(enumC0135bb14, new U8(t8A9));
        EnumC0135bb enumC0135bb25 = EnumC0135bb.EVENT_TYPE_CUSTOM_EVENT;
        T8 t8A10 = U8.a();
        t8A10.d = new Of();
        map3.put(enumC0135bb25, new U8(t8A10));
        map3.put(enumC0135bb15, u82);
        map3.put(enumC0135bb17, u85);
        map3.put(enumC0135bb18, u85);
        map3.put(enumC0135bb19, u83);
        map3.put(enumC0135bb20, u83);
        map3.put(enumC0135bb21, u83);
        map3.put(enumC0135bb22, u84);
        map3.put(enumC0135bb, u86);
        map3.put(enumC0135bb16, u86);
        map3.put(enumC0135bb13, u82);
        map3.put(enumC0135bb23, u82);
        map3.put(enumC0135bb24, u83);
        d = Collections.unmodifiableMap(map3);
    }

    public static C0314i9 a(Long l, Long l2, Boolean bool) {
        C0314i9 c0314i9 = new C0314i9();
        if (l != null) {
            c0314i9.a = l.longValue();
            c0314i9.b = ((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(l.longValue() * 1000) / 1000;
        }
        if (l2 != null) {
            c0314i9.c = l2.longValue();
        }
        if (bool != null) {
            c0314i9.d = bool.booleanValue();
        }
        return c0314i9;
    }

    public static void a(C0262g9 c0262g9) {
        C0210e9[] c0210e9Arr = c0262g9.c;
        if (c0210e9Arr != null) {
            for (C0210e9 c0210e9 : c0210e9Arr) {
            }
        }
    }
}
