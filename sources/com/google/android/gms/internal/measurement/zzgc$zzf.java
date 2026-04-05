package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zzf extends zzkg implements zzlo {
    private static final zzgc$zzf zzc;
    private static volatile zzlz zzd;
    private int zze;
    private int zzf = 14;
    private int zzg = 11;
    private int zzh = 60;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgc$zzf.zzc);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zzf();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zzf.class) {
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

    static {
        zzgc$zzf zzgc_zzf = new zzgc$zzf();
        zzc = zzgc_zzf;
        zzkg.zza(zzgc$zzf.class, zzgc_zzf);
    }

    private zzgc$zzf() {
    }
}
