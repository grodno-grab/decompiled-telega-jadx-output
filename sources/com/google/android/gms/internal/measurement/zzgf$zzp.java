package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzp extends zzkg implements zzlo {
    private static final zzgf$zzp zzc;
    private static volatile zzlz zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    public final double zza() {
        return this.zzk;
    }

    public final float zzb() {
        return this.zzj;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza() {
            zzam();
            zzgf$zzp.zza((zzgf$zzp) this.zza);
            return this;
        }

        public final zza zzb() {
            zzam();
            zzgf$zzp.zzb((zzgf$zzp) this.zza);
            return this;
        }

        public final zza zzc() {
            zzam();
            zzgf$zzp.zzc((zzgf$zzp) this.zza);
            return this;
        }

        public final zza zza(double d) {
            zzam();
            zzgf$zzp.zza((zzgf$zzp) this.zza, d);
            return this;
        }

        public final zza zza(long j) {
            zzam();
            zzgf$zzp.zza((zzgf$zzp) this.zza, j);
            return this;
        }

        public final zza zza(String str) {
            zzam();
            zzgf$zzp.zza((zzgf$zzp) this.zza, str);
            return this;
        }

        public final zza zzb(long j) {
            zzam();
            zzgf$zzp.zzb((zzgf$zzp) this.zza, j);
            return this;
        }

        public final zza zzb(String str) {
            zzam();
            zzgf$zzp.zzb((zzgf$zzp) this.zza, str);
            return this;
        }

        private zza() {
            super(zzgf$zzp.zzc);
        }
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzf;
    }

    public static zza zze() {
        return (zza) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzp();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzp.class) {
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

    public final String zzg() {
        return this.zzg;
    }

    public final String zzh() {
        return this.zzh;
    }

    static /* synthetic */ void zza(zzgf$zzp zzgf_zzp) {
        zzgf_zzp.zze &= -33;
        zzgf_zzp.zzk = 0.0d;
    }

    static /* synthetic */ void zzb(zzgf$zzp zzgf_zzp) {
        zzgf_zzp.zze &= -9;
        zzgf_zzp.zzi = 0L;
    }

    static /* synthetic */ void zzc(zzgf$zzp zzgf_zzp) {
        zzgf_zzp.zze &= -5;
        zzgf_zzp.zzh = zzc.zzh;
    }

    static /* synthetic */ void zza(zzgf$zzp zzgf_zzp, double d) {
        zzgf_zzp.zze |= 32;
        zzgf_zzp.zzk = d;
    }

    static /* synthetic */ void zza(zzgf$zzp zzgf_zzp, long j) {
        zzgf_zzp.zze |= 8;
        zzgf_zzp.zzi = j;
    }

    static /* synthetic */ void zza(zzgf$zzp zzgf_zzp, String str) {
        str.getClass();
        zzgf_zzp.zze |= 2;
        zzgf_zzp.zzg = str;
    }

    static /* synthetic */ void zzb(zzgf$zzp zzgf_zzp, long j) {
        zzgf_zzp.zze |= 1;
        zzgf_zzp.zzf = j;
    }

    static /* synthetic */ void zzb(zzgf$zzp zzgf_zzp, String str) {
        str.getClass();
        zzgf_zzp.zze |= 4;
        zzgf_zzp.zzh = str;
    }

    static {
        zzgf$zzp zzgf_zzp = new zzgf$zzp();
        zzc = zzgf_zzp;
        zzkg.zza(zzgf$zzp.class, zzgf_zzp);
    }

    private zzgf$zzp() {
    }

    public final boolean zzi() {
        return (this.zze & 32) != 0;
    }

    public final boolean zzj() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzk() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzl() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zze & 4) != 0;
    }
}
