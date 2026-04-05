package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgr$zzc extends zzkg implements zzlo {
    private static final zzgr$zzc zzc;
    private static volatile zzlz zzd;
    private int zze;
    private zzkm zzf = zzkg.zzcl();
    private zzgr$zza zzg;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgr$zzc.zzc);
        }
    }

    public final zzgr$zza zza() {
        zzgr$zza zzgr_zza = this.zzg;
        return zzgr_zza == null ? zzgr$zza.zzc() : zzgr_zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgq.zza[i - 1]) {
            case 1:
                return new zzgr$zzc();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzgr$zzd.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgr$zzc.class) {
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

    public final List zzc() {
        return this.zzf;
    }

    static {
        zzgr$zzc zzgr_zzc = new zzgr$zzc();
        zzc = zzgr_zzc;
        zzkg.zza(zzgr$zzc.class, zzgr_zzc);
    }

    private zzgr$zzc() {
    }
}
