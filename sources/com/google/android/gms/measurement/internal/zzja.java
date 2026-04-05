package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzja implements Callable {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ zzig zzb;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        this.zzb.zza.zzs();
        return new zzap(this.zzb.zza.zza(this.zza.zza));
    }

    zzja(zzig zzigVar, zzp zzpVar) {
        this.zza = zzpVar;
        this.zzb = zzigVar;
    }
}
