package com.google.android.gms.internal.measurement;

import org.telegram.tgnet.ConnectionsManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzjj extends zzjk {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzj;

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzjk
    public final int zza(int i) throws zzkp {
        if (i < 0) {
            throw zzkp.zzf();
        }
        int iZzc = i + zzc();
        if (iZzc < 0) {
            throw zzkp.zzg();
        }
        int i2 = this.zzj;
        if (iZzc > i2) {
            throw zzkp.zzi();
        }
        this.zzj = iZzc;
        zzab();
        return i2;
    }

    private zzjj(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.zzj = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.zzd = bArr;
        this.zze = i2 + i;
        this.zzg = i;
        this.zzh = i;
    }

    private final void zzab() {
        int i = this.zze + this.zzf;
        this.zze = i;
        int i2 = i - this.zzh;
        int i3 = this.zzj;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.zzf = i4;
            this.zze = i - i4;
            return;
        }
        this.zzf = 0;
    }
}
