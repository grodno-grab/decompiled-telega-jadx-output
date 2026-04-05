package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgr$zza extends zzkg implements zzlo {
    private static final zzgr$zza zzc;
    private static volatile zzlz zzd;
    private zzkm zze = zzkg.zzcl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        private zza() {
            super(zzgr$zza.zzc);
        }
    }

    public final int zza() {
        return this.zze.size();
    }

    public static zzgr$zza zzc() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgq.zza[i - 1]) {
            case 1:
                return new zzgr$zza();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgr$zzb.class});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgr$zza.class) {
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

    public final List zzd() {
        return this.zze;
    }

    static {
        zzgr$zza zzgr_zza = new zzgr$zza();
        zzc = zzgr_zza;
        zzkg.zza(zzgr$zza.class, zzgr_zza);
    }

    private zzgr$zza() {
    }
}
