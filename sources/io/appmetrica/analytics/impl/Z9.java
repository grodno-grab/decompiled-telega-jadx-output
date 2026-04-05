package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class Z9 {
    public static volatile Z9 c;
    public final Context a;
    public final HashMap b = new HashMap();

    public Z9(Context context) {
        this.a = context;
    }

    public static final Z9 a(Context context) {
        if (c == null) {
            synchronized (Reflection.getOrCreateKotlinClass(Z9.class)) {
                try {
                    if (c == null) {
                        c = new Z9(context);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Z9 z9 = c;
        if (z9 != null) {
            return z9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
        return null;
    }

    public final synchronized C0689x9 b(String str) {
        Object c0689x9;
        try {
            HashMap map = this.b;
            c0689x9 = map.get(str);
            if (c0689x9 == null) {
                c0689x9 = new C0689x9(this.a, str);
                map.put(str, c0689x9);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C0689x9) c0689x9;
    }

    public final synchronized void a(String str) {
        this.b.remove(str);
    }
}
