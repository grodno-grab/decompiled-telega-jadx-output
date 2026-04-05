package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0646vg {
    public C0646vg(Oa oa) {
    }

    public static Oa a(Context context, IHandlerExecutor iHandlerExecutor) {
        C0320ig c0320ig;
        if (ReflectionUtils.detectClassExists("com.android.installreferrer.api.InstallReferrerClient")) {
            try {
                c0320ig = new C0320ig(context, iHandlerExecutor);
            } catch (Throwable unused) {
                c0320ig = null;
            }
        } else {
            c0320ig = null;
        }
        return c0320ig == null ? new C0621ug() : c0320ig;
    }
}
