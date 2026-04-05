package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Set;
import kotlin.collections.SetsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0172cm {
    public static final Set a = SetsKt.setOf((Object[]) new String[]{"appmetrica_clids", StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID});
    public static final SystemTimeProvider b = new SystemTimeProvider();
    public static final C3 c = new C3();

    public static final boolean a(String str) {
        return !(str == null || str.length() == 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0017 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(io.appmetrica.analytics.impl.C0249fm r5, java.util.Collection r6, java.util.Map r7, kotlin.jvm.functions.Function0 r8) {
        /*
            r0 = 1
            if (r6 == 0) goto Lad
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto Lb
            goto Lad
        Lb:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L13
            goto Lad
        L13:
            java.util.Iterator r6 = r6.iterator()
        L17:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lad
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            switch(r2) {
                case -1367801046: goto L85;
                case 155670667: goto L75;
                case 299713912: goto L65;
                case 530949152: goto L4c;
                case 703740463: goto L3c;
                case 1117383061: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L8d
        L2b:
            java.lang.String r2 = "appmetrica_device_id"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L34
            goto L8d
        L34:
            java.lang.String r1 = r5.a
            boolean r1 = a(r1)
            goto Laa
        L3c:
            java.lang.String r2 = "appmetrica_report_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L45
            goto L8d
        L45:
            java.lang.String r1 = r5.j
            boolean r1 = a(r1)
            goto Laa
        L4c:
            java.lang.String r2 = "appmetrica_clids"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L55
            goto L8d
        L55:
            io.appmetrica.analytics.impl.C3 r1 = io.appmetrica.analytics.impl.AbstractC0172cm.c
            java.lang.Object r2 = r8.invoke()
            io.appmetrica.analytics.impl.z3 r2 = (io.appmetrica.analytics.impl.C0733z3) r2
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.C3.a(r7, r5, r2)
            goto Laa
        L65:
            java.lang.String r2 = "appmetrica_device_id_hash"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6e
            goto L8d
        L6e:
            java.lang.String r1 = r5.b
            boolean r1 = a(r1)
            goto Laa
        L75:
            java.lang.String r2 = "appmetrica_get_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7e
            goto L8d
        L7e:
            java.lang.String r1 = r5.i
            boolean r1 = a(r1)
            goto Laa
        L85:
            java.lang.String r2 = "appmetrica_uuid"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La4
        L8d:
            boolean r1 = r5.w
            if (r1 != 0) goto Lac
            long r1 = r5.o
            io.appmetrica.analytics.impl.Cm r3 = r5.z
            int r3 = r3.a
            long r3 = (long) r3
            long r1 = r1 + r3
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r3 = io.appmetrica.analytics.impl.AbstractC0172cm.b
            long r3 = r3.currentTimeSeconds()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L17
            goto Lac
        La4:
            java.lang.String r1 = r5.d
            boolean r1 = a(r1)
        Laa:
            if (r1 != 0) goto L17
        Lac:
            r0 = 0
        Lad:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.AbstractC0172cm.a(io.appmetrica.analytics.impl.fm, java.util.Collection, java.util.Map, kotlin.jvm.functions.Function0):boolean");
    }
}
