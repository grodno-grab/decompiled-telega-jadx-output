package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zznz implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zznx zzb;

    zznz(zznx zznxVar, long j) {
        this.zza = j;
        this.zzb = zznxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznx.zza(this.zzb, this.zza);
    }
}
