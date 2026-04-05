package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzio implements Callable {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzig zzb;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        this.zzb.zza.zzs();
        return this.zzb.zza.zzf().zzk(this.zza);
    }

    zzio(zzig zzigVar, String str) {
        this.zza = str;
        this.zzb = zzigVar;
    }
}
