package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class Yl {
    public final C0690xa a;
    public final W9 b;
    public final Fi c;
    public final C0744ze d;
    public final Hm e;
    public final C0256g3 f;
    public final C0458o2 g;
    public final C0290hb h;
    public final Em i;
    public final C0543rd j;
    public final D9 k;

    public Yl() {
        this(new C0290hb(), new C0690xa(), new W9(), new Fi(), new C0744ze(), new Hm(), new C0256g3(), new C0458o2(), new Em(), new C0543rd(), new D9());
    }

    public final void a(C0198dm c0198dm, C0238fb c0238fb) {
        long jOptLong;
        long jOptLong2;
        String string;
        ArrayList arrayListA;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = c0238fb.optJSONObject("queries");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("list")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("host")) != null) {
            c0198dm.g = jSONObjectOptJSONObject3.optString("url", null);
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = c0238fb.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject5 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject5 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                if (jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.has("value")) {
                    map.put(next, jSONObjectOptJSONObject6.getString("value"));
                }
            }
            c0198dm.j = Fm.a((Map) map);
        }
        JSONObject jSONObjectOptJSONObject7 = c0238fb.optJSONObject(CommonUrlParts.LOCALE);
        String string2 = "";
        c0198dm.m = (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject("country")) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", "");
        JSONObject jSONObjectOptJSONObject8 = c0238fb.optJSONObject("time");
        if (jSONObjectOptJSONObject8 != null) {
            try {
                c0198dm.l = Long.valueOf(jSONObjectOptJSONObject8.getLong("max_valid_difference_seconds"));
            } catch (Throwable unused2) {
            }
        }
        C0652vm c0652vm = new C0652vm();
        JSONObject jSONObjectOptJSONObject9 = c0238fb.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject9 != null) {
            c0652vm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject9, "disabled_reporting_interval_seconds", c0652vm.a);
        }
        this.e.getClass();
        c0198dm.p = new Gm(c0652vm.a);
        this.b.getClass();
        C0552rm c0552rm = new C0552rm();
        try {
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = c0238fb.get("features");
            } catch (Throwable unused3) {
            }
            JSONObject jSONObjectOptJSONObject10 = ((JSONObject) jSONObject2).optJSONObject("list");
            if (jSONObjectOptJSONObject10 != null) {
                C0334j4 c0334j4 = new C0334j4();
                c0334j4.a = W9.a(jSONObjectOptJSONObject10, "permissions_collecting", c0552rm.a);
                c0334j4.b = W9.a(jSONObjectOptJSONObject10, "features_collecting", c0552rm.b);
                c0334j4.c = W9.a(jSONObjectOptJSONObject10, "google_aid", c0552rm.c);
                c0334j4.d = W9.a(jSONObjectOptJSONObject10, "sim_info", c0552rm.d);
                c0334j4.e = W9.a(jSONObjectOptJSONObject10, "huawei_oaid", c0552rm.e);
                c0334j4.f = jSONObjectOptJSONObject10.has("ssl_pinning") ? Boolean.valueOf(jSONObjectOptJSONObject10.getJSONObject("ssl_pinning").getBoolean("enabled")) : null;
                c0198dm.b = new C0385l4(c0334j4);
            }
        } catch (Throwable unused4) {
        }
        this.a.getClass();
        try {
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = c0238fb.get("query_hosts");
            } catch (Throwable unused5) {
            }
            JSONObject jSONObjectOptJSONObject11 = ((JSONObject) jSONObject3).optJSONObject("list");
            if (jSONObjectOptJSONObject11 != null) {
                try {
                    string = jSONObjectOptJSONObject11.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused6) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    c0198dm.d = string;
                }
                ArrayList arrayListA2 = C0690xa.a(jSONObjectOptJSONObject11, "report");
                if (!lo.a((Collection) arrayListA2)) {
                    c0198dm.e = arrayListA2;
                }
                try {
                    string2 = jSONObjectOptJSONObject11.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    c0198dm.f = string2;
                }
                ArrayList arrayListA3 = C0690xa.a(jSONObjectOptJSONObject11, "startup");
                if (!lo.a((Collection) arrayListA3)) {
                    c0198dm.c = arrayListA3;
                }
                ArrayList arrayListA4 = C0690xa.a(jSONObjectOptJSONObject11, "diagnostic");
                if (!lo.a((Collection) arrayListA4)) {
                    c0198dm.n = arrayListA4;
                }
                HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject11.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!C0690xa.a.contains(next2) && (arrayListA = C0690xa.a(jSONObjectOptJSONObject11, next2)) != null) {
                        map2.put(next2, arrayListA);
                    }
                }
                c0198dm.o = map2;
            }
        } catch (Throwable unused8) {
        }
        this.c.getClass();
        C0677wm c0677wm = new C0677wm();
        JSONObject jSONObjectOptJSONObject12 = c0238fb.optJSONObject("retry_policy");
        int iOptInt = c0677wm.w;
        int iOptInt2 = c0677wm.x;
        if (jSONObjectOptJSONObject12 != null) {
            iOptInt = jSONObjectOptJSONObject12.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject12.optInt("exponential_multiplier", c0677wm.x);
        }
        c0198dm.q = new RetryPolicyConfig(iOptInt, iOptInt2);
        this.d.getClass();
        if (c0198dm.b.a) {
            JSONObject jSONObjectOptJSONObject13 = c0238fb.optJSONObject("permissions_collecting");
            C0602tm c0602tm = new C0602tm();
            if (jSONObjectOptJSONObject13 != null) {
                jOptLong = jSONObjectOptJSONObject13.optLong("check_interval_seconds", c0602tm.a);
                jOptLong2 = jSONObjectOptJSONObject13.optLong("force_send_interval_seconds", c0602tm.b);
            } else {
                jOptLong = c0602tm.a;
                jOptLong2 = c0602tm.b;
            }
            c0198dm.k = new C0694xe(jOptLong, jOptLong2);
        }
        C0256g3 c0256g3 = this.f;
        c0256g3.getClass();
        C0478om c0478om = new C0478om();
        JSONObject jSONObjectOptJSONObject14 = c0238fb.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject14 != null) {
            c0478om.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject14, "last_known_location_ttl", c0478om.a);
        }
        c0256g3.a.getClass();
        c0198dm.r = new C0179d3(c0478om.a);
        this.g.getClass();
        C0458o2.a(c0198dm, c0238fb);
        Em em = this.i;
        em.getClass();
        JSONObject jSONObjectOptJSONObject15 = c0238fb.optJSONObject("startup_update");
        C0627um c0627um = new C0627um();
        Integer numA = AbstractC0264gb.a(jSONObjectOptJSONObject15, "interval_seconds", null);
        if (numA != null) {
            c0627um.a = numA.intValue();
        }
        em.a.getClass();
        c0198dm.t = new Cm(c0627um.a);
        Map<String, Yc> mapC = this.j.a.c();
        C0519qd c0519qd = new C0519qd(c0238fb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Yc> entry : mapC.entrySet()) {
            Object objInvoke = c0519qd.invoke(entry);
            if (objInvoke != null) {
                linkedHashMap.put(entry.getKey(), objInvoke);
            }
        }
        c0198dm.u = linkedHashMap;
        C9 c9 = this.k.a;
        C0528qm c0528qm = new C0528qm();
        JSONObject jSONObjectOptJSONObject16 = c0238fb.optJSONObject("external_attribution");
        if (jSONObjectOptJSONObject16 != null) {
            c0528qm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject16, "collecting_interval_seconds", c0528qm.a);
        }
        c9.getClass();
        c0198dm.v = new B9(c0528qm.a);
    }

    public Yl(C0290hb c0290hb, C0690xa c0690xa, W9 w9, Fi fi2, C0744ze c0744ze, Hm hm, C0256g3 c0256g3, C0458o2 c0458o2, Em em, C0543rd c0543rd, D9 d9) {
        this.a = c0690xa;
        this.b = w9;
        this.c = fi2;
        this.d = c0744ze;
        this.e = hm;
        this.f = c0256g3;
        this.g = c0458o2;
        this.h = c0290hb;
        this.i = em;
        this.j = c0543rd;
        this.k = d9;
    }
}
