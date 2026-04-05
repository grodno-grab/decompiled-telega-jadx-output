package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zze extends zzkg implements zzlo {
    private static final zzgf$zze zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf;
    private long zzg;

    public final int zza() {
        return this.zzf;
    }

    public final long zzb() {
        return this.zzg;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(long j) {
            zzam();
            zzgf$zze.zza((zzgf$zze) this.zza, j);
            return this;
        }

        public final zza zza(int i) {
            zzam();
            zzgf$zze.zza((zzgf$zze) this.zza, i);
            return this;
        }

        private zza() {
            super(zzgf$zze.zzc);
        }
    }

    public static zza zzc() {
        return (zza) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zze();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zze.class) {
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

    static /* synthetic */ void zza(zzgf$zze zzgf_zze, long j) {
        zzgf_zze.zze |= 2;
        zzgf_zze.zzg = j;
    }

    static /* synthetic */ void zza(zzgf$zze zzgf_zze, int i) {
        zzgf_zze.zze |= 1;
        zzgf_zze.zzf = i;
    }

    static {
        zzgf$zze zzgf_zze = new zzgf$zze();
        zzc = zzgf_zze;
        zzkg.zza(zzgf$zze.class, zzgf_zze);
    }

    private zzgf$zze() {
    }

    public final boolean zze() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }
}
