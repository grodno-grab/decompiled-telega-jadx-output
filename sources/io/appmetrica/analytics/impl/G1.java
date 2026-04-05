package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.internal.AppMetricaService;

/* JADX INFO: loaded from: classes4.dex */
public final class G1 {
    public final SafePackageManager a = new SafePackageManager();

    public final Intent a(Context context) {
        Bundle bundle;
        C0143bj c0143bj;
        C0128b4.l().u.getClass();
        Intent data = new Intent(context, (Class<?>) AppMetricaService.class).setAction("io.appmetrica.analytics.IAppMetricaService").setData(new Uri.Builder().scheme(G7.b).authority(context.getPackageName()).path("client").appendQueryParameter("pid", String.valueOf(Process.myPid())).appendQueryParameter("psid", Bf.c).build());
        ApplicationInfo applicationInfo = this.a.getApplicationInfo(context, context.getPackageName(), 128);
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = data.putExtras(bundle);
        C0128b4 c0128b4L = C0128b4.l();
        synchronized (c0128b4L) {
            try {
                if (c0128b4L.o == null) {
                    C0143bj c0143bj2 = new C0143bj();
                    c0128b4L.o = c0143bj2;
                    c0128b4L.h.a(c0143bj2);
                }
                c0143bj = c0128b4L.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        ScreenInfo screenInfoB = c0143bj.b(context);
        return intentPutExtras.putExtra("screen_size", screenInfoB != null ? AbstractC0264gb.a(screenInfoB) : null);
    }
}
