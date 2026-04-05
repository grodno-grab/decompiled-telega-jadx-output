package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfw$zzc;
import com.google.android.gms.internal.measurement.zzfw$zze;
import com.google.android.gms.internal.measurement.zzgf$zzp;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzad extends zzaa {
    private zzfw$zze zzg;
    private final /* synthetic */ zzx zzh;

    @Override // com.google.android.gms.measurement.internal.zzaa
    final int zza() {
        return this.zzg.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    final boolean zzc() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzad(zzx zzxVar, String str, int i, zzfw$zze zzfw_zze) {
        super(str, i);
        this.zzh = zzxVar;
        this.zzg = zzfw_zze;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean zza(Long l, Long l2, zzgf$zzp zzgf_zzp, boolean z) {
        Object[] objArr = com.google.android.gms.internal.measurement.zzoh.zza() && this.zzh.zze().zzf(this.zza, zzbn.zzbx);
        boolean zZzf = this.zzg.zzf();
        boolean zZzg = this.zzg.zzg();
        boolean zZzh = this.zzg.zzh();
        Object[] objArr2 = zZzf || zZzg || zZzh;
        Boolean boolZza = null;
        boolZza = null;
        boolZza = null;
        boolZza = null;
        boolZza = null;
        if (z && objArr2 == false) {
            this.zzh.zzj().zzq().zza("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzi() ? Integer.valueOf(this.zzg.zza()) : null);
            return true;
        }
        zzfw$zzc zzfw_zzcZzb = this.zzg.zzb();
        boolean zZzf2 = zzfw_zzcZzb.zzf();
        if (zzgf_zzp.zzk()) {
            if (!zzfw_zzcZzb.zzh()) {
                this.zzh.zzj().zzr().zza("No number filter for long property. property", this.zzh.zzi().zzc(zzgf_zzp.zzg()));
            } else {
                boolZza = zzaa.zza(zzaa.zza(zzgf_zzp.zzc(), zzfw_zzcZzb.zzc()), zZzf2);
            }
        } else if (zzgf_zzp.zzi()) {
            if (!zzfw_zzcZzb.zzh()) {
                this.zzh.zzj().zzr().zza("No number filter for double property. property", this.zzh.zzi().zzc(zzgf_zzp.zzg()));
            } else {
                boolZza = zzaa.zza(zzaa.zza(zzgf_zzp.zza(), zzfw_zzcZzb.zzc()), zZzf2);
            }
        } else if (zzgf_zzp.zzm()) {
            if (!zzfw_zzcZzb.zzj()) {
                if (!zzfw_zzcZzb.zzh()) {
                    this.zzh.zzj().zzr().zza("No string or number filter defined. property", this.zzh.zzi().zzc(zzgf_zzp.zzg()));
                } else if (zzpj.zzb(zzgf_zzp.zzh())) {
                    boolZza = zzaa.zza(zzaa.zza(zzgf_zzp.zzh(), zzfw_zzcZzb.zzc()), zZzf2);
                } else {
                    this.zzh.zzj().zzr().zza("Invalid user property value for Numeric number filter. property, value", this.zzh.zzi().zzc(zzgf_zzp.zzg()), zzgf_zzp.zzh());
                }
            } else {
                boolZza = zzaa.zza(zzaa.zza(zzgf_zzp.zzh(), zzfw_zzcZzb.zzd(), this.zzh.zzj()), zZzf2);
            }
        } else {
            this.zzh.zzj().zzr().zza("User property has no value, property", this.zzh.zzi().zzc(zzgf_zzp.zzg()));
        }
        this.zzh.zzj().zzq().zza("Property filter result", boolZza == null ? "null" : boolZza);
        if (boolZza == null) {
            return false;
        }
        this.zzc = Boolean.TRUE;
        if (zZzh && !boolZza.booleanValue()) {
            return true;
        }
        if (!z || this.zzg.zzf()) {
            this.zzd = boolZza;
        }
        if (boolZza.booleanValue() && objArr2 != false && zzgf_zzp.zzl()) {
            long jZzd = zzgf_zzp.zzd();
            if (l != null) {
                jZzd = l.longValue();
            }
            if (objArr != false && this.zzg.zzf() && !this.zzg.zzg() && l2 != null) {
                jZzd = l2.longValue();
            }
            if (this.zzg.zzg()) {
                this.zzf = Long.valueOf(jZzd);
            } else {
                this.zze = Long.valueOf(jZzd);
            }
        }
        return true;
    }
}
