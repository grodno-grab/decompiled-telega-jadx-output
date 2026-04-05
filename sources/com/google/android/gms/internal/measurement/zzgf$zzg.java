package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgf$zzg extends zzkg implements zzlo {
    private static final zzgf$zzg zzc;
    private static volatile zzlz zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    public static zza zza() {
        return (zza) zzc.zzcg();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    protected final Object zza(int i, Object obj, Object obj2) {
        switch (zzgi.zza[i - 1]) {
            case 1:
                return new zzgf$zzg();
            case 2:
                return new zza();
            case 3:
                return zzkg.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzlz zzcVar = zzd;
                if (zzcVar == null) {
                    synchronized (zzgf$zzg.class) {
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

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
    public static final class zza extends zzkg.zza implements zzlo {
        public final zza zza(long j) {
            zzam();
            zzgf$zzg.zza((zzgf$zzg) this.zza, j);
            return this;
        }

        public final zza zza(String str) {
            zzam();
            zzgf$zzg.zza((zzgf$zzg) this.zza, str);
            return this;
        }

        private zza() {
            super(zzgf$zzg.zzc);
        }
    }

    static /* synthetic */ void zza(zzgf$zzg zzgf_zzg, long j) {
        zzgf_zzg.zze |= 2;
        zzgf_zzg.zzg = j;
    }

    static /* synthetic */ void zza(zzgf$zzg zzgf_zzg, String str) {
        str.getClass();
        zzgf_zzg.zze |= 1;
        zzgf_zzg.zzf = str;
    }

    static {
        zzgf$zzg zzgf_zzg = new zzgf$zzg();
        zzc = zzgf_zzg;
        zzkg.zza(zzgf$zzg.class, zzgf_zzg);
    }

    private zzgf$zzg() {
    }
}
