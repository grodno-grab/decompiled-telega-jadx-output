package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzid implements Runnable {
    private final /* synthetic */ zzjs zza;
    private final /* synthetic */ zzic zzb;

    zzid(zzic zzicVar, zzjs zzjsVar) {
        this.zza = zzjsVar;
        this.zzb = zzicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzic.zza(this.zzb, this.zza);
        this.zzb.zza(this.zza.zzg);
    }
}
