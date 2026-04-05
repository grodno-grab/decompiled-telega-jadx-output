package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzoy implements zzgu {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzpi zzb;
    private final /* synthetic */ zzou zzc;

    zzoy(zzou zzouVar, String str, zzpi zzpiVar) {
        this.zza = str;
        this.zzb = zzpiVar;
        this.zzc = zzouVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgu
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.zzc.zza(this.zza, i, th, bArr, this.zzb);
    }
}
