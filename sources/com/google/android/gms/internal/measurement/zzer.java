package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzer extends zzed.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzed zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzer(zzed zzedVar, String str) {
        super(zzedVar);
        this.zzc = str;
        this.zzd = zzedVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzed.zzb
    final void zza() {
        ((zzdl) Preconditions.checkNotNull(this.zzd.zzj)).beginAdUnitExposure(this.zzc, this.zzb);
    }
}
