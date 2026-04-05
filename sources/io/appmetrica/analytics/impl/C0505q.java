package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0505q {
    public final WeakHashMap a = new WeakHashMap();

    public final boolean a(Activity activity, EnumC0480p enumC0480p) {
        if (activity != null && this.a.get(activity) == enumC0480p) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.a.put(activity, enumC0480p);
        return true;
    }
}
