package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public class H3 {
    public final Bf a;
    public final CounterConfiguration b;

    public H3(Bf bf, CounterConfiguration counterConfiguration) {
        this.a = bf;
        this.b = counterConfiguration;
    }

    public static H3 a(Context context, Bundle bundle) {
        Bf bf;
        String str = Bf.c;
        if (bundle != null) {
            try {
                bf = (Bf) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
                bf = null;
            }
        } else {
            bf = null;
        }
        CounterConfiguration counterConfigurationFromBundle = CounterConfiguration.fromBundle(bundle);
        if (counterConfigurationFromBundle == null || bf == null || !context.getPackageName().equals(bf.a.getAsString("PROCESS_CFG_PACKAGE_NAME")) || bf.a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue() != AppMetrica.getLibraryApiLevel()) {
            return null;
        }
        return new H3(bf, counterConfigurationFromBundle);
    }

    public final CounterConfiguration b() {
        return this.b;
    }

    public final String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.a + ", mCounterConfiguration=" + this.b + '}';
    }

    public final Bf a() {
        return this.a;
    }
}
