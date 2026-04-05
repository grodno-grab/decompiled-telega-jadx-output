package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzmc implements Runnable {
    private final /* synthetic */ zzlw zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzlz zzc;

    zzmc(zzlz zzlzVar, zzlw zzlwVar, long j) {
        this.zza = zzlwVar;
        this.zzb = j;
        this.zzc = zzlzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        zzlz zzlzVar = this.zzc;
        zzlzVar.zza = null;
        zzlzVar.zzq().zza((zzlw) null);
    }
}
