package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzgf$zzm;
import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzd extends zzkg implements zzlo {
    private static final zzgf$zzd zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private zzgf$zzm zzg;
    private zzgf$zzm zzh;
    private boolean zzi;

    public final int zza() {
        return this.zzf;
    }

    public static zza zzb() {
        return (zza) zzc.zzcg();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(int i) {
            zzam();
            zzgf$zzd.zza((zzgf$zzd) this.zza, i);
            return this;
        }

        public final zza zza(zzgf$zzm.zza zzaVar) {
            zzam();
            zzgf$zzd.zza((zzgf$zzd) this.zza, (zzgf$zzm) ((zzkg) zzaVar.zzaj()));
            return this;
        }

        public final zza zza(boolean z) {
            zzam();
            zzgf$zzd.zza((zzgf$zzd) this.zza, z);
            return this;
        }

        public final zza zza(zzgf$zzm zzgf_zzm) {
            zzam();
            zzgf$zzd.zzb((zzgf$zzd) this.zza, zzgf_zzm);
            return this;
        }

        private zza() {
            super(zzgf$zzd.zzc);
        }
    }

    public final zzgf$zzm zzd() {
        zzgf$zzm zzgf_zzm = this.zzg;
        return zzgf_zzm == null ? zzgf$zzm.zzg() : zzgf_zzm;
    }

    public final zzgf$zzm zze() {
        zzgf$zzm zzgf_zzm = this.zzh;
        return zzgf_zzm == null ? zzgf$zzm.zzg() : zzgf_zzm;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzd();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzd.class) {
                        try {
                            zzcVar = zzd;
                            if (zzcVar == null) {
                                zzcVar = new zzkg.zzc(zzc);
                                zzd = zzcVar;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return zzcVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    static /* synthetic */ void zza(zzgf$zzd zzgf_zzd, int i) {
        zzgf_zzd.zze |= 1;
        zzgf_zzd.zzf = i;
    }

    static /* synthetic */ void zza(zzgf$zzd zzgf_zzd, zzgf$zzm zzgf_zzm) {
        zzgf_zzm.getClass();
        zzgf_zzd.zzg = zzgf_zzm;
        zzgf_zzd.zze |= 2;
    }

    static /* synthetic */ void zza(zzgf$zzd zzgf_zzd, boolean z) {
        zzgf_zzd.zze |= 8;
        zzgf_zzd.zzi = z;
    }

    static /* synthetic */ void zzb(zzgf$zzd zzgf_zzd, zzgf$zzm zzgf_zzm) {
        zzgf_zzm.getClass();
        zzgf_zzd.zzh = zzgf_zzm;
        zzgf_zzd.zze |= 4;
    }

    static {
        zzgf$zzd zzgf_zzd = new zzgf$zzd();
        zzc = zzgf_zzd;
        zzkg.zza(zzgf$zzd.class, zzgf_zzd);
    }

    private zzgf$zzd() {
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 4) != 0;
    }
}
