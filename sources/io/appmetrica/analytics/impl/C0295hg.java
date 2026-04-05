package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0295hg implements InstallReferrerStateListener {
    public final /* synthetic */ C0320ig a;
    public final /* synthetic */ InterfaceC0571sg b;

    public C0295hg(C0320ig c0320ig, InterfaceC0571sg interfaceC0571sg) {
        this.a = c0320ig;
        this.b = interfaceC0571sg;
    }

    public static final void a(C0320ig c0320ig, InterfaceC0571sg interfaceC0571sg) {
        InstallReferrerClient installReferrerClient;
        try {
            try {
                ReferrerDetails installReferrer = c0320ig.b.getInstallReferrer();
                interfaceC0571sg.a(new C0447ng(installReferrer.getInstallReferrer(), installReferrer.getReferrerClickTimestampSeconds(), installReferrer.getInstallBeginTimestampSeconds(), EnumC0422mg.c));
                installReferrerClient = c0320ig.b;
            } catch (Throwable th) {
                try {
                    interfaceC0571sg.a(th);
                    installReferrerClient = c0320ig.b;
                } catch (Throwable th2) {
                    try {
                        c0320ig.b.endConnection();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
            installReferrerClient.endConnection();
        } catch (Throwable unused2) {
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerSetupFinished(int i) {
        if (i == 0) {
            final C0320ig c0320ig = this.a;
            ICommonExecutor iCommonExecutor = c0320ig.a;
            final InterfaceC0571sg interfaceC0571sg = this.b;
            iCommonExecutor.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.hg$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C0295hg.a(c0320ig, interfaceC0571sg);
                }
            });
            return;
        }
        this.a.a(this.b, new IllegalStateException("Referrer check failed with error " + i));
    }
}
