package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgr$zzb extends zzkg implements zzlo {
    private static final zzgr$zzb zzc;
    private static volatile zzlz zzd;
    private int zze;
    private String zzf = "";
    private zzkm zzg = zzkg.zzcl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgr$zzb.zzc);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgq.zza[i - 1]) {
            case 1:
                return new zzgr$zzb();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzgr$zzd.class});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgr$zzb.class) {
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

    public final List zzc() {
        return this.zzg;
    }

    static {
        zzgr$zzb zzgr_zzb = new zzgr$zzb();
        zzc = zzgr_zzb;
        zzkg.zza(zzgr$zzb.class, zzgr_zzb);
    }

    private zzgr$zzb() {
    }
}
