package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0286h7 {
    public final Context a;
    public final int b;
    public final xo c;
    public final C0738z8 d;
    public final C0305i0 e;
    public final J8 f;
    public final C0363k7 g;
    public final P5 h;

    public C0286h7(Context context, Tk tk, int i, xo xoVar, C0738z8 c0738z8, C0305i0 c0305i0, J8 j8, C0363k7 c0363k7) {
        this.a = context;
        this.b = i;
        this.c = xoVar;
        this.d = c0738z8;
        this.e = c0305i0;
        this.f = j8;
        this.g = c0363k7;
        this.h = c0738z8.a;
    }

    public static String b() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        C0479on c0479onC = C0441na.I.C();
        C0260g7 c0260g7 = new C0260g7(ref$ObjectRef);
        synchronized (c0479onC) {
            c0479onC.b.a(c0260g7);
        }
        return (String) ref$ObjectRef.element;
    }

    public final C0183d7 a() {
        long jOptLong;
        Io io2;
        Integer numValueOf = Integer.valueOf(this.h.e);
        String name = this.h.getName();
        String value = this.h.getValue();
        xo xoVar = this.c;
        int i = this.b;
        synchronized (xoVar) {
            try {
                JSONObject jSONObjectA = xoVar.a.a();
                JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("numbers_of_type");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jOptLong = jSONObjectOptJSONObject.optLong(String.valueOf(i));
                jSONObjectOptJSONObject.put(String.valueOf(i), 1 + jOptLong);
                xoVar.a.a(jSONObjectA.put("numbers_of_type", jSONObjectOptJSONObject));
            } catch (Throwable th) {
                throw th;
            }
        }
        Long lValueOf = Long.valueOf(jOptLong);
        C0363k7 c0363k7 = this.g;
        c0363k7.getClass();
        Kb kbM = C0441na.I.m();
        Location userLocation = kbM.getUserLocation();
        if (userLocation != null) {
            int i2 = Io.b;
            Location location = new Location(userLocation);
            String provider = location.getProvider();
            location.setProvider("");
            io2 = new Io(location, provider);
        } else {
            Location systemLocation = kbM.getSystemLocation();
            io2 = systemLocation != null ? new Io(new Location(systemLocation), "") : null;
        }
        boolean z = c0363k7.a.d;
        Double dValueOf = io2 != null ? Double.valueOf(io2.getLatitude()) : null;
        Double dValueOf2 = io2 != null ? Double.valueOf(io2.getLongitude()) : null;
        Long lValueOf2 = io2 != null ? Long.valueOf(io2.getTime()) : null;
        Integer numValueOf2 = io2 != null ? Integer.valueOf((int) io2.getAccuracy()) : null;
        Integer numValueOf3 = io2 != null ? Integer.valueOf((int) io2.getBearing()) : null;
        Integer numValueOf4 = io2 != null ? Integer.valueOf((int) io2.getSpeed()) : null;
        C0312i7 c0312i7 = new C0312i7(Boolean.valueOf(z), dValueOf2, dValueOf, io2 != null ? Integer.valueOf((int) io2.getAltitude()) : null, numValueOf3, numValueOf2, numValueOf4, lValueOf2, io2 != null ? io2.getProvider() : null, io2 != null ? io2.a : null);
        String str = this.h.c;
        C0305i0 c0305i0 = this.e;
        String str2 = c0305i0.a;
        Long lValueOf3 = Long.valueOf(c0305i0.b);
        Integer numValueOf5 = Integer.valueOf(this.h.g);
        Context context = this.a;
        Ce ce = Ge.a;
        Integer num = (Integer) Ge.c.a((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", NetworkType.UNDEFINED, new Fe()));
        num.intValue();
        String strB = b();
        I8 i8 = this.d.b;
        P5 p5 = this.h;
        return new C0183d7(numValueOf, name, value, lValueOf, c0312i7, str, str2, lValueOf3, numValueOf5, num, strB, i8, p5.h, p5.k, p5.l, p5.n, p5.o, this.f.fromModel(p5.p));
    }

    public /* synthetic */ C0286h7(Context context, Tk tk, int i, xo xoVar, C0738z8 c0738z8, C0373kh c0373kh, C0305i0 c0305i0) {
        this(context, tk, i, xoVar, c0738z8, c0305i0, new J8(), new C0363k7(c0373kh));
    }
}
