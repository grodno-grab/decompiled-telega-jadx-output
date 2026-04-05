package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0276gn {
    public final C0730z0 a;
    public final Ho b;
    public final C0455o c;
    public final Wk d;
    public final E5 e;
    public final C0160ca f;

    public C0276gn(C0730z0 c0730z0, Ho ho, C0455o c0455o, Wk wk, E5 e5, C0160ca c0160ca) {
        this.a = c0730z0;
        this.b = ho;
        this.c = c0455o;
        this.d = wk;
        this.e = e5;
        this.f = c0160ca;
    }

    public static Intent a(Activity activity) {
        return (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.gn$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C0276gn.b((Activity) obj);
            }
        });
    }

    public static final Intent b(Activity activity) {
        return activity.getIntent();
    }

    public C0276gn(C0730z0 c0730z0, Ho ho) {
        this(c0730z0, ho, C0128b4.l().a(), C0128b4.l().o(), C0128b4.l().h(), C0128b4.l().k());
    }
}
