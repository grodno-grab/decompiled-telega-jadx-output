package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class J1 {
    public final C0491pa a = new C0491pa();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    public final void a() {
    }

    public final void a(Intent intent, int i) {
    }

    public final void a(Intent intent, int i, int i2) {
    }

    public final void a(Configuration configuration) {
    }

    public final void b() {
    }

    public final void c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.b.entrySet()) {
                I1 i1 = (I1) entry.getKey();
                if (((H1) entry.getValue()).a(intent)) {
                    i1.a(intent);
                }
            }
        }
    }

    public final void d(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                C0491pa c0491pa = this.a;
                Integer numValueOf = Integer.valueOf(a(intent));
                Collection collection = (Collection) c0491pa.a.get(action);
                if (collection != null && collection.remove(numValueOf)) {
                    if (collection.isEmpty() && c0491pa.b) {
                        c0491pa.a.remove(action);
                    }
                    new ArrayList(collection);
                }
            }
            for (Map.Entry entry : this.c.entrySet()) {
                I1 i1 = (I1) entry.getKey();
                if (((H1) entry.getValue()).a(intent)) {
                    i1.a(intent);
                }
            }
        }
    }

    public final void b(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.b.entrySet()) {
                I1 i1 = (I1) entry.getKey();
                if (((H1) entry.getValue()).a(intent)) {
                    i1.a(intent);
                }
            }
        }
    }

    public final void a(I1 i1) {
        this.c.put(i1, new H1() { // from class: io.appmetrica.analytics.impl.J1$$ExternalSyntheticLambda1
            @Override // io.appmetrica.analytics.impl.H1
            public final boolean a(Intent intent) {
                return J1.a(this.f$0, intent);
            }
        });
    }

    public static final boolean a(J1 j1, Intent intent) {
        Collection collection;
        j1.getClass();
        return Intrinsics.areEqual("io.appmetrica.analytics.IAppMetricaService", intent.getAction()) && ((collection = (Collection) j1.a.a.get("io.appmetrica.analytics.IAppMetricaService")) == null || collection.size() == 0);
    }

    public static int a(Intent intent) {
        Uri data = intent.getData();
        if (data != null && Intrinsics.areEqual(data.getPath(), "/client")) {
            try {
                String queryParameter = data.getQueryParameter("pid");
                Intrinsics.checkNotNull(queryParameter);
                return Integer.parseInt(queryParameter);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public final void c(I1 i1) {
        this.b.put(i1, new H1() { // from class: io.appmetrica.analytics.impl.J1$$ExternalSyntheticLambda2
            @Override // io.appmetrica.analytics.impl.H1
            public final boolean a(Intent intent) {
                return J1.c(this.f$0, intent);
            }
        });
    }

    public static final boolean c(J1 j1, Intent intent) {
        j1.getClass();
        return Intrinsics.areEqual("io.appmetrica.analytics.IAppMetricaService", intent.getAction());
    }

    public final void b(I1 i1) {
        this.b.put(i1, new H1() { // from class: io.appmetrica.analytics.impl.J1$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.H1
            public final boolean a(Intent intent) {
                return J1.b(this.f$0, intent);
            }
        });
    }

    public static final boolean b(J1 j1, Intent intent) {
        Collection collection;
        j1.getClass();
        return Intrinsics.areEqual("io.appmetrica.analytics.IAppMetricaService", intent.getAction()) && (collection = (Collection) j1.a.a.get("io.appmetrica.analytics.IAppMetricaService")) != null && collection.size() == 1;
    }
}
