package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzco {
    public static final zzco zza;
    static final zzco zzb;

    static {
        zzcn zzcnVarZza = new zzcd().zza("").zza(false).zza(zzcq.ALL_CHECKS);
        zzcp zzcpVar = zzcp.READ_AND_WRITE;
        zza = zzcnVarZza.zza(zzcpVar).zza();
        zzb = new zzcd().zza("").zza(false).zza(zzcq.NO_CHECKS).zza(zzcpVar).zza();
        new zzcd().zza("").zza(false).zza(zzcq.SKIP_COMPLIANCE_CHECK).zza(zzcpVar).zza();
    }

    public abstract zzcc zza();

    public abstract zzcb zzb();

    public abstract zzcq zzc();

    public abstract zzcp zzd();

    public abstract String zze();

    public abstract boolean zzf();
}
