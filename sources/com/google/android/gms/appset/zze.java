package com.google.android.gms.appset;

import com.google.android.gms.common.Feature;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: compiled from: com.google.android.gms:play-services-appset@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zze {
    public static final Feature zza;
    public static final Feature[] zzb;

    static {
        Feature feature = new Feature(CommonUrlParts.APP_SET_ID, 1L);
        zza = feature;
        zzb = new Feature[]{feature};
    }
}
