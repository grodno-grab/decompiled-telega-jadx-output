package io.appmetrica.analytics.impl;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0320ig implements Oa {
    public final ICommonExecutor a;
    public final InstallReferrerClient b;

    public C0320ig(Context context, ICommonExecutor iCommonExecutor) {
        this.a = iCommonExecutor;
        this.b = InstallReferrerClient.newBuilder(context).build();
    }

    public static final void b(InterfaceC0571sg interfaceC0571sg, Throwable th) {
        interfaceC0571sg.a(th);
    }

    @Override // io.appmetrica.analytics.impl.Oa
    public final void a(InterfaceC0571sg interfaceC0571sg) throws Throwable {
        this.b.startConnection(new C0295hg(this, interfaceC0571sg));
    }

    public final void a(final InterfaceC0571sg interfaceC0571sg, final Throwable th) {
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.ig$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0320ig.b(interfaceC0571sg, th);
            }
        });
    }
}
