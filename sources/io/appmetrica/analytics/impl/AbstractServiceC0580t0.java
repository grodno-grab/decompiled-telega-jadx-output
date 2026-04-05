package io.appmetrica.analytics.impl;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractServiceC0580t0 extends Service {
    public L1 a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        return l1.a(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        l1.a(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.a == null) {
            this.a = new L1(this, new C0605u0(this));
        }
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        l1.b();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        l1.c();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        l1.b(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        return l1.a(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        L1 l1 = this.a;
        if (l1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            l1 = null;
        }
        return l1.c(intent);
    }
}
