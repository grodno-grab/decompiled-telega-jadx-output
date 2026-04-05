package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzov implements zzow {
    private static final zzhx zza;
    private static final zzhx zzb;
    private static final zzhx zzc;
    private static final zzhx zzd;
    private static final zzhx zze;
    private static final zzhx zzf;

    @Override // com.google.android.gms.internal.measurement.zzow
    public final double zza() {
        return ((Double) zzc.zza()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final long zzb() {
        return ((Long) zzb.zza()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final long zzc() {
        return ((Long) zzd.zza()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final long zzd() {
        return ((Long) zze.zza()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final String zze() {
        return (String) zzf.zza();
    }

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zzifVarZza.zza("measurement.test.boolean_flag", false);
        zzb = zzifVarZza.zza("measurement.test.cached_long_flag", -1L);
        zzc = zzifVarZza.zza("measurement.test.double_flag", -3.0d);
        zzd = zzifVarZza.zza("measurement.test.int_flag", -2L);
        zze = zzifVarZza.zza("measurement.test.long_flag", -1L);
        zzf = zzifVarZza.zza("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final boolean zzf() {
        return ((Boolean) zza.zza()).booleanValue();
    }
}
