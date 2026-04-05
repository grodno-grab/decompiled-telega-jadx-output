package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzok extends zzjf implements zzjh {
    protected final zzou zzg;

    public zzx zzg() {
        return this.zzg.zzc();
    }

    public zzar zzh() {
        return this.zzg.zzf();
    }

    public zzhm zzm() {
        return this.zzg.zzi();
    }

    public zznp zzo() {
        return this.zzg.zzn();
    }

    public zzos zzp() {
        return this.zzg.zzo();
    }

    public zzpj h_() {
        return this.zzg.zzp();
    }

    zzok(zzou zzouVar) {
        super(zzouVar.zzk());
        Preconditions.checkNotNull(zzouVar);
        this.zzg = zzouVar;
    }
}
