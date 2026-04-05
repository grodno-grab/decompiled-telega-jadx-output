package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpn implements zzpo {
    private static final zzhx zza;
    private static final zzhx zzb;
    private static final zzhx zzc;
    private static final zzhx zzd;
    private static final zzhx zze;
    private static final zzhx zzf;
    private static final zzhx zzg;

    static {
        zzif zzifVarZza = new zzif(zzhu.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zzifVarZza.zza("measurement.sgtm.client.scion_upload_action.dev", false);
        zzb = zzifVarZza.zza("measurement.sgtm.client.upload_on_backgrounded.dev", false);
        zzc = zzifVarZza.zza("measurement.sgtm.google_signal.enable", false);
        zzd = zzifVarZza.zza("measurement.sgtm.no_proxy.client.dev", false);
        zze = zzifVarZza.zza("measurement.sgtm.no_proxy.service", false);
        zzifVarZza.zza("measurement.sgtm.preview_mode_enabled", true);
        zzifVarZza.zza("measurement.sgtm.rollout_percentage_fix", true);
        zzifVarZza.zza("measurement.sgtm.service", true);
        zzf = zzifVarZza.zza("measurement.sgtm.service.batching_on_backgrounded", false);
        zzg = zzifVarZza.zza("measurement.sgtm.upload_queue", false);
        zzifVarZza.zza("measurement.id.sgtm", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zza() {
        return ((Boolean) zza.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zzb() {
        return ((Boolean) zzb.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zzc() {
        return ((Boolean) zzc.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zzd() {
        return ((Boolean) zzd.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zze() {
        return ((Boolean) zze.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zzf() {
        return ((Boolean) zzf.zza()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpo
    public final boolean zzg() {
        return ((Boolean) zzg.zza()).booleanValue();
    }
}
