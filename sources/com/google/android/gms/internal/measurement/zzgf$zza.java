package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zza extends zzkg implements zzlo {
    private static final zzgf$zza zzc;
    private static volatile zzlz zzd;
    private int zze;
    private long zzi;
    private long zzm;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final long zza() {
            return ((zzgf$zza) this.zza).zza();
        }

        public final long zzb() {
            return ((zzgf$zza) this.zza).zzb();
        }

        public final zza zzc() {
            zzam();
            zzgf$zza.zza((zzgf$zza) this.zza);
            return this;
        }

        public final zza zzd() {
            zzam();
            zzgf$zza.zzb((zzgf$zza) this.zza);
            return this;
        }

        public final zza zze() {
            zzam();
            zzgf$zza.zzc((zzgf$zza) this.zza);
            return this;
        }

        public final zza zzf() {
            zzam();
            zzgf$zza.zzd((zzgf$zza) this.zza);
            return this;
        }

        public final zza zzg() {
            zzam();
            zzgf$zza.zze((zzgf$zza) this.zza);
            return this;
        }

        public final zza zzh() {
            zzam();
            zzgf$zza.zzf((zzgf$zza) this.zza);
            return this;
        }

        public final zza zza(String str) {
            zzam();
            zzgf$zza.zza((zzgf$zza) this.zza, str);
            return this;
        }

        public final zza zzb(String str) {
            zzam();
            zzgf$zza.zzb((zzgf$zza) this.zza, str);
            return this;
        }

        public final zza zzc(String str) {
            zzam();
            zzgf$zza.zzc((zzgf$zza) this.zza, str);
            return this;
        }

        public final zza zza(long j) {
            zzam();
            zzgf$zza.zza((zzgf$zza) this.zza, j);
            return this;
        }

        public final zza zzb(long j) {
            zzam();
            zzgf$zza.zzb((zzgf$zza) this.zza, j);
            return this;
        }

        public final zza zzd(String str) {
            zzam();
            zzgf$zza.zzd((zzgf$zza) this.zza, str);
            return this;
        }

        public final zza zze(String str) {
            zzam();
            zzgf$zza.zze((zzgf$zza) this.zza, str);
            return this;
        }

        public final zza zzf(String str) {
            zzam();
            zzgf$zza.zzf((zzgf$zza) this.zza, str);
            return this;
        }

        private zza() {
            super(zzgf$zza.zzc);
        }
    }

    public final long zza() {
        return this.zzi;
    }

    public final long zzb() {
        return this.zzm;
    }

    public static zza zzc() {
        return (zza) zzc.zzcg();
    }

    public static zzgf$zza zze() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zza();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zza.class) {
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

    public final String zzf() {
        return this.zzh;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final String zzh() {
        return this.zzf;
    }

    public final String zzi() {
        return this.zzl;
    }

    public final String zzj() {
        return this.zzk;
    }

    public final String zzk() {
        return this.zzj;
    }

    static /* synthetic */ void zza(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -5;
        zzgf_zza.zzh = zzc.zzh;
    }

    static /* synthetic */ void zzb(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -3;
        zzgf_zza.zzg = zzc.zzg;
    }

    static /* synthetic */ void zzc(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -2;
        zzgf_zza.zzf = zzc.zzf;
    }

    static /* synthetic */ void zzd(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -65;
        zzgf_zza.zzl = zzc.zzl;
    }

    static /* synthetic */ void zze(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -33;
        zzgf_zza.zzk = zzc.zzk;
    }

    static /* synthetic */ void zzf(zzgf$zza zzgf_zza) {
        zzgf_zza.zze &= -17;
        zzgf_zza.zzj = zzc.zzj;
    }

    static /* synthetic */ void zza(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 4;
        zzgf_zza.zzh = str;
    }

    static /* synthetic */ void zzb(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 2;
        zzgf_zza.zzg = str;
    }

    static /* synthetic */ void zzc(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 1;
        zzgf_zza.zzf = str;
    }

    static /* synthetic */ void zza(zzgf$zza zzgf_zza, long j) {
        zzgf_zza.zze |= 8;
        zzgf_zza.zzi = j;
    }

    static /* synthetic */ void zzb(zzgf$zza zzgf_zza, long j) {
        zzgf_zza.zze |= 128;
        zzgf_zza.zzm = j;
    }

    static /* synthetic */ void zzd(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 64;
        zzgf_zza.zzl = str;
    }

    static /* synthetic */ void zze(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 32;
        zzgf_zza.zzk = str;
    }

    static /* synthetic */ void zzf(zzgf$zza zzgf_zza, String str) {
        str.getClass();
        zzgf_zza.zze |= 16;
        zzgf_zza.zzj = str;
    }

    static {
        zzgf$zza zzgf_zza = new zzgf$zza();
        zzc = zzgf_zza;
        zzkg.zza(zzgf$zza.class, zzgf_zza);
    }

    private zzgf$zza() {
    }

    public final boolean zzl() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzn() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzo() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzp() {
        return (this.zze & 128) != 0;
    }

    public final boolean zzq() {
        return (this.zze & 64) != 0;
    }

    public final boolean zzr() {
        return (this.zze & 32) != 0;
    }

    public final boolean zzs() {
        return (this.zze & 16) != 0;
    }
}
