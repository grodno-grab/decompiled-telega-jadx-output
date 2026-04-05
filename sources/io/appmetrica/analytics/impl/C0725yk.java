package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0725yk {
    public final C0105a7 a;
    public Y6 b;
    public S2 c;
    public T2 d;
    public C0566sb e;
    public C0591tb f;
    public C0578sn g;
    public C0603tn h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();

    public C0725yk(File file) {
        this.a = new C0105a7(file);
    }

    public final IBinaryDataHelper a(Context context) {
        S2 s2 = this.c;
        if (s2 != null) {
            return s2;
        }
        S2 s22 = new S2(new C0527ql(f(context)), "binary_data");
        this.c = s22;
        return s22;
    }

    public final synchronized IBinaryDataHelper b(Context context) {
        T2 t2;
        t2 = this.d;
        if (t2 == null) {
            t2 = new T2(a(context));
            this.d = t2;
        }
        return t2;
    }

    public final synchronized IBinaryDataHelper c(Context context) {
        return a(context);
    }

    public final synchronized Ha d(Context context) {
        C0591tb c0591tb;
        try {
            c0591tb = this.f;
            if (c0591tb == null) {
                C0566sb c0566sb = this.e;
                if (c0566sb == null) {
                    c0566sb = new C0566sb(new C0527ql(f(context)));
                    this.e = c0566sb;
                }
                c0591tb = new C0591tb(c0566sb);
                this.f = c0591tb;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0591tb;
    }

    public final synchronized Ha e(Context context) {
        C0566sb c0566sb;
        c0566sb = this.e;
        if (c0566sb == null) {
            c0566sb = new C0566sb(new C0527ql(f(context)));
            this.e = c0566sb;
        }
        return c0566sb;
    }

    public final synchronized Y6 f(Context context) {
        Y6 y6;
        try {
            y6 = this.b;
            if (y6 == null) {
                C0105a7 c0105a7 = this.a;
                String strA = new Z6(c0105a7.a, c0105a7.b, true).a(context, new C0247fk());
                M6 m6 = AbstractC0660w5.c;
                m6.getClass();
                HashMap map = new HashMap();
                map.put("preferences", InterfaceC0585t5.a);
                map.put("binary_data", AbstractC0535r5.a);
                map.put("temp_cache", AbstractC0653vn.a);
                Iterator<ModuleServicesDatabase> it = C0441na.I.p().b().iterator();
                while (it.hasNext()) {
                    for (TableDescription tableDescription : it.next().getTables()) {
                        map.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                    }
                }
                C0302hn c0302hn = m6.c;
                W6 w6 = m6.a;
                U6 u6 = w6.e;
                V6 v6 = w6.f;
                C0491pa c0491pa = new C0491pa(false);
                c0491pa.a(114, new C0273gk());
                Iterator<ModuleServicesDatabase> it2 = C0441na.I.p().b().iterator();
                while (it2.hasNext()) {
                    Iterator<TableDescription> it3 = it2.next().getTables().iterator();
                    while (it3.hasNext()) {
                        for (Map.Entry<Integer, DatabaseScript> entry : it3.next().getDatabaseProviderUpgradeScript().entrySet()) {
                            c0491pa.a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                C0379kn c0379kn = new C0379kn("service database", map);
                c0302hn.getClass();
                y6 = new Y6(context, strA, new C0327in(u6, v6, c0491pa, c0379kn), PublicLogger.getAnonymousInstance());
                this.b = y6;
            }
        } catch (Throwable th) {
            throw th;
        }
        return y6;
    }

    public final synchronized Y6 c(Context context, Q4 q4) {
        Object y6;
        try {
            String str = new H4(q4).a;
            LinkedHashMap linkedHashMap = this.i;
            y6 = linkedHashMap.get(str);
            if (y6 == null) {
                C0105a7 c0105a7 = this.a;
                String strA = new Z6(c0105a7.a, c0105a7.b, false).a(context, new H4(q4));
                M6 m6 = AbstractC0660w5.c;
                m6.getClass();
                String str2 = q4.b;
                if (str2 == null) {
                    str2 = "main";
                }
                String str3 = String.format("component-%s", str2);
                C0302hn c0302hn = m6.c;
                W6 w6 = m6.a;
                O6 o6 = w6.a;
                P6 p6 = w6.b;
                C0491pa c0491pa = new C0491pa(false);
                c0491pa.a(112, new K4());
                C0379kn c0379kn = new C0379kn(str3, m6.b.a);
                c0302hn.getClass();
                y6 = new Y6(context, strA, new C0327in(o6, p6, c0491pa, c0379kn), PublicLogger.getAnonymousInstance());
                linkedHashMap.put(str, y6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Y6) y6;
    }

    public final synchronized IBinaryDataHelper a(Context context, Q4 q4) {
        Object s2;
        try {
            String str = new H4(q4).a;
            LinkedHashMap linkedHashMap = this.k;
            s2 = linkedHashMap.get(str);
            if (s2 == null) {
                s2 = new S2(new C0527ql(c(context, q4)), "binary_data");
                linkedHashMap.put(str, s2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (IBinaryDataHelper) s2;
    }

    public final synchronized Ha b(Context context, Q4 q4) {
        Object c0566sb;
        try {
            String str = new H4(q4).a;
            LinkedHashMap linkedHashMap = this.j;
            c0566sb = linkedHashMap.get(str);
            if (c0566sb == null) {
                c0566sb = new C0566sb(new C0527ql(c(context, q4)));
                linkedHashMap.put(str, c0566sb);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Ha) c0566sb;
    }
}
