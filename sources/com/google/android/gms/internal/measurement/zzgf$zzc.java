package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzc extends zzkg implements zzlo {
    private static final zzgf$zzc zzc;
    private static volatile zzlz zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    public static zza zza() {
        return (zza) zzc.zzcg();
    }

    public static zzgf$zzc zzc() {
        return zzc;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(boolean z) {
            zzam();
            zzgf$zzc.zza((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zzb(boolean z) {
            zzam();
            zzgf$zzc.zzb((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zzc(boolean z) {
            zzam();
            zzgf$zzc.zzc((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zzd(boolean z) {
            zzam();
            zzgf$zzc.zzd((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zze(boolean z) {
            zzam();
            zzgf$zzc.zze((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zzf(boolean z) {
            zzam();
            zzgf$zzc.zzf((zzgf$zzc) this.zza, z);
            return this;
        }

        public final zza zzg(boolean z) {
            zzam();
            zzgf$zzc.zzg((zzgf$zzc) this.zza, z);
            return this;
        }

        private zza() {
            super(zzgf$zzc.zzc);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzc();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzc.class) {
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

    static /* synthetic */ void zza(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 32;
        zzgf_zzc.zzk = z;
    }

    static /* synthetic */ void zzb(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 16;
        zzgf_zzc.zzj = z;
    }

    static /* synthetic */ void zzc(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 1;
        zzgf_zzc.zzf = z;
    }

    static /* synthetic */ void zzd(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 64;
        zzgf_zzc.zzl = z;
    }

    static /* synthetic */ void zze(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 2;
        zzgf_zzc.zzg = z;
    }

    static /* synthetic */ void zzf(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 4;
        zzgf_zzc.zzh = z;
    }

    static /* synthetic */ void zzg(zzgf$zzc zzgf_zzc, boolean z) {
        zzgf_zzc.zze |= 8;
        zzgf_zzc.zzi = z;
    }

    static {
        zzgf$zzc zzgf_zzc = new zzgf$zzc();
        zzc = zzgf_zzc;
        zzkg.zza(zzgf$zzc.class, zzgf_zzc);
    }

    private zzgf$zzc() {
    }

    public final boolean zzd() {
        return this.zzk;
    }

    public final boolean zze() {
        return this.zzj;
    }

    public final boolean zzf() {
        return this.zzf;
    }

    public final boolean zzg() {
        return this.zzl;
    }

    public final boolean zzh() {
        return this.zzg;
    }

    public final boolean zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        return this.zzi;
    }
}
