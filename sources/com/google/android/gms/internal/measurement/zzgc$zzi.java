package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zzi extends zzkg implements zzlo {
    private static final zzgc$zzi zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzi;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgc$zzi.zzc);
        }
    }

    public final int zza() {
        return this.zzi;
    }

    public static zzgc$zzi zzc() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zzi();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zzi.class) {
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

    public final String zzd() {
        return this.zzg;
    }

    public final String zze() {
        return this.zzj;
    }

    public final String zzf() {
        return this.zzf;
    }

    static {
        zzgc$zzi zzgc_zzi = new zzgc$zzi();
        zzc = zzgc_zzi;
        zzkg.zza(zzgc$zzi.class, zzgc_zzi);
    }

    private zzgc$zzi() {
    }
}
