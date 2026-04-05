package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzgf$zzj;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpi {
    private long zza;
    private zzgf$zzj zzb;
    private String zzc;
    private Map zzd;
    private zzlu zze;
    private long zzf;

    public final long zza() {
        return this.zza;
    }

    public final zzon zzb() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.zzd.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return new zzon(this.zza, this.zzb.zzce(), this.zzc, bundle, this.zze.zza(), this.zzf);
    }

    public final zzov zzc() {
        return new zzov(this.zzc, this.zzd, this.zze);
    }

    public final zzgf$zzj zzd() {
        return this.zzb;
    }

    public final String zze() {
        return this.zzc;
    }

    private zzpi(long j, zzgf$zzj zzgf_zzj, String str, Map map, zzlu zzluVar, long j2, long j3) {
        this.zza = j;
        this.zzb = zzgf_zzj;
        this.zzc = str;
        this.zzd = map;
        this.zze = zzluVar;
        this.zzf = j3;
    }
}
