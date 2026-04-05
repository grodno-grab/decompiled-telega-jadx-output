package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgc$zzb extends zzkg implements zzlo {
    private static final zzgc$zzb zzc;
    private static volatile zzlz zzd;
    private int zze;
    private String zzf = "";
    private zzkm zzg = zzkg.zzcl();
    private boolean zzh;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgc$zzb.zzc);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgb.zza[i - 1]) {
            case 1:
                return new zzgc$zzb();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", zzgc$zzg.class, "zzh"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgc$zzb.class) {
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

    public final String zzb() {
        return this.zzf;
    }

    static {
        zzgc$zzb zzgc_zzb = new zzgc$zzb();
        zzc = zzgc_zzb;
        zzkg.zza(zzgc$zzb.class, zzgc_zzb);
    }

    private zzgc$zzb() {
    }
}
