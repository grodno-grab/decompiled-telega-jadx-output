package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0532r2 {
    public final LocationManager a;

    public C0532r2(Context context) {
        this((LocationManager) context.getSystemService("location"));
    }

    public C0532r2(LocationManager locationManager) {
        this.a = locationManager;
    }
}
